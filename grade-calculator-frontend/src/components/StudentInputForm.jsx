import React, { useState } from 'react';

export default function StudentInputForm({ onSubmit }) {
  const [subject, setSubject] = useState('');
  const [mark, setMark] = useState('');
  const [marksList, setMarksList] = useState([]);

  const handleAddMark = (e) => {
    e.preventDefault();
    const parsedMark = parseInt(mark, 10);
    
    // Defensive Programming: Validate input (0-100) before adding
    if (parsedMark >= 0 && parsedMark <= 100 && subject.trim() !== '') {
      const newList = [...marksList, { subjectName: subject, marksObtained: parsedMark }];
      setMarksList(newList);
      setSubject('');
      setMark('');
    } else {
      alert("Invalid input! Marks must be between 0 and 100.");
    }
  };

  return (
    <div className="card">
      <h2>1. Input Phase (Data Acquisition)</h2>
      <form onSubmit={handleAddMark}>
        <input 
          type="text" 
          placeholder="Subject Name (e.g., Math)" 
          value={subject} 
          onChange={(e) => setSubject(e.target.value)} 
        />
        <input 
          type="number" 
          placeholder="Marks (0-100)" 
          value={mark} 
          onChange={(e) => setMark(e.target.value)} 
        />
        <button type="submit">+ Add Subject</button>
      </form>

      <ul className="subject-list">
        {marksList.map((m, index) => (
          <li key={index}>{m.subjectName}: {m.marksObtained}/100</li>
        ))}
      </ul>

      {marksList.length > 0 && (
        <button className="submit-btn" onClick={() => onSubmit(marksList)}>
          Execute Processing Core
        </button>
      )}
    </div>
  );
}