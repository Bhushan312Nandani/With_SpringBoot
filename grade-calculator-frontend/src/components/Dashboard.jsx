import React from 'react';
import { useLazyQuery } from '@apollo/client';
import StudentInputForm from './StudentInputForm';
import ReportCard from './ReportCard';
import { CALCULATE_GRADES } from '../graphql/queries';

export default function Dashboard() {
  // useLazyQuery allows us to trigger the API call exactly when we click the button
  const [calculate, { loading, error, data }] = useLazyQuery(CALCULATE_GRADES);

  const handleProcessData = (marksList) => {
    // Send the array of marks over the network to the Java Backend
    calculate({ variables: { marks: marksList } });
  };

  return (
    <main className="dashboard">
      <StudentInputForm onSubmit={handleProcessData} />
      
      {loading && <p className="status">Processing data via Rules Engine...</p>}
      {error && <p className="status error">System Error: {error.message}</p>}
      
      {/* If we have data back from the server, render the Report Card */}
      {data && <ReportCard report={data.calculateGrades} />}
    </main>
  );
}