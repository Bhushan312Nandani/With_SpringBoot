import { gql } from '@apollo/client';

// This matches the schema.graphqls contract we wrote on the backend!
export const CALCULATE_GRADES = gql`
  query CalculateGrades($marks: [MarkInput!]!) {
    calculateGrades(marks: $marks) {
      totalMarks
      averagePercentage
      grade
    }
  }
`;