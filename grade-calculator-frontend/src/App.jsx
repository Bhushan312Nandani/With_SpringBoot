import React from 'react';
import { ApolloClient, InMemoryCache, ApolloProvider, HttpLink } from '@apollo/client';
import Dashboard from './components/Dashboard';
import './styles/global.css';

// The updated bridge to your Phase 3 Spring Boot Server using HttpLink
const client = new ApolloClient({
  link: new HttpLink({ uri: 'http://localhost:8080/graphql' }),
  cache: new InMemoryCache(),
});

function App() {
  return (
    <ApolloProvider client={client}>
      <div className="app-container">
        <header>
          <h1>DecodeLabs Enterprise Grade System</h1>
          <p>Deterministic Rules Engine Dashboard</p>
        </header>
        <Dashboard />
      </div>
    </ApolloProvider>
  );
}

export default App;