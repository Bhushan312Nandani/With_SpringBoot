import React from 'react';

export default function ReportCard({ report }) {
  if (!report) return null;

  return (
    <div className="card report-card">
      <h2>3. Output Phase (Presentation)</h2>
      <div className="report-grid">
        <div className="stat">
          <span>Total Marks</span>
          <strong>{report.totalMarks}</strong>
        </div>
        <div className="stat">
          <span>Average</span>
          {/* Replicating the %.2f%% format specifier from Java */}
          <strong>{report.averagePercentage.toFixed(2)}%</strong>
        </div>
        <div className="stat grade">
          <span>Final Grade</span>
          <strong>{report.grade}</strong>
        </div>
      </div>
    </div>
  );
}