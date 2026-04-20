import { useEffect, useState } from 'react';
import { Tender } from '../types/index';
import { tenderAPI } from '../services/api';

export default function TenderList() {
  const [tenders, setTenders] = useState<Tender[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    fetchTenders();
  }, []);

  const fetchTenders = async () => {
    try {
      setLoading(true);
      const response = await tenderAPI.getAllTenders();
      setTenders(response.data);
      setError(null);
    } catch (err) {
      setError('Failed to fetch tenders');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="container">Loading tenders...</div>;
  }

  if (error) {
    return <div className="container error">{error}</div>;
  }

  return (
    <div className="container">
      <h2>Tenders</h2>
      {tenders.length === 0 ? (
        <p>No tenders found</p>
      ) : (
        <table className="table">
          <thead>
            <tr>
              <th>Tender Number</th>
              <th>Title</th>
              <th>Category</th>
              <th>Status</th>
              <th>Closing Date</th>
            </tr>
          </thead>
          <tbody>
            {tenders.map((tender) => (
              <tr key={tender.id}>
                <td>{tender.tenderNumber}</td>
                <td>{tender.title}</td>
                <td>{tender.category}</td>
                <td>{tender.status}</td>
                <td>{new Date(tender.closingDate).toLocaleDateString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

