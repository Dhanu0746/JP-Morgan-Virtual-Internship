import React, { useState } from "react";
import {
  BarChart,
  Bar,
  XAxis,
  YAxis,
  Tooltip,
  ResponsiveContainer
} from "recharts";

function StockDashboard() {
  const [symbol, setSymbol] = useState("");
  const [stock, setStock] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const fetchStock = async () => {
    if (!symbol) return;

    try {
      setLoading(true);
      setError("");
      setStock(null);

      const response = await fetch(`/api/stocks/${symbol}`);
      const data = await response.json();

      if (!response.ok) {
        setError(data.error || "Something went wrong");
      } else {
        setStock(data);
      }
    } catch {
      setError("Backend not reachable");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div
      style={{
        padding: "30px",
        fontFamily: "Arial",
        display: "flex",
        flexDirection: "column",
        alignItems: "center"
      }}
    >
      <h2>📈 Stock Dashboard</h2>

      {/* Input Section */}
      <div style={{ marginBottom: "20px" }}>
        <input
          type="text"
          placeholder="Enter stock symbol (AAPL)"
          value={symbol}
          onChange={(e) => setSymbol(e.target.value.toUpperCase())}
          style={{ padding: "6px" }}
        />
        <button
          onClick={fetchStock}
          disabled={loading}
          style={{ marginLeft: "10px", padding: "6px 12px" }}
        >
          {loading ? "Loading..." : "Get Stock"}
        </button>
      </div>

      {/* Error Message */}
      {error && (
        <div style={{ color: "red", marginBottom: "15px" }}>
          ⚠️ {error}
        </div>
      )}

      {/* Stock Card */}
      {stock && (
        <>
          <div
            style={{
              padding: "18px",
              borderRadius: "10px",
              border: "1px solid #ddd",
              width: "320px",
              boxShadow: "0 4px 10px rgba(0,0,0,0.1)",
              textAlign: "left"
            }}
          >
            <h3>{stock.symbol}</h3>
            <p><b>Price:</b> {stock.price}</p>
            <p><b>Previous Close:</b> {stock.previousClose}</p>

            <p
              style={{
                color: stock.change.startsWith("-") ? "red" : "green",
                fontWeight: "bold"
              }}
            >
              Change: {stock.change} ({stock.changePercent})
            </p>

            <p><b>Last Updated:</b> {stock.lastUpdated}</p>
          </div>

          {/* Chart */}
          <div style={{ marginTop: "30px", width: "360px", height: "250px" }}>
            <h4>Price Comparison</h4>
            <ResponsiveContainer width="100%" height="100%">
              <BarChart
                data={[
                  { name: "Previous Close", value: Number(stock.previousClose) },
                  { name: "Current Price", value: Number(stock.price) }
                ]}
              >
                <XAxis dataKey="name" />
                <YAxis />
                <Tooltip />
                <Bar dataKey="value" />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </>
      )}
    </div>
  );
}

export default StockDashboard;
