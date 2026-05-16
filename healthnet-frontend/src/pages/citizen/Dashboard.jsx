import Card from '../../components/ui/Card.jsx';
import { useAuth } from '../../context/AuthContext.jsx';
export default function CitizenDashboard(){
  const { user } = useAuth();
  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold">Welcome, {user?.fullName}</h1>
      <div className="grid grid-cols-3 gap-4">
        <Card title="Health Profile">View and update your records.</Card>
        <Card title="Vaccinations">Track your immunization history.</Card>
        <Card title="Public Alerts">Outbreak and advisory notifications.</Card>
      </div>
    </div>
  );
}
