import Card from '../../components/ui/Card.jsx';

export default function Notifications(){
  const mockNotifications = [
    { id: 1, type: 'OUTBREAK', title: 'Dengue Fever Alert', message: 'Outbreak detected in your district', date: '2026-05-15', region: 'Metropolitan Area' },
    { id: 2, type: 'APPOINTMENT', title: 'Appointment Scheduled', message: 'Dr. Sharma has scheduled a follow-up visit', date: '2026-05-14', nextDate: '2026-05-20' },
    { id: 3, type: 'VACCINATION', title: 'Vaccination Reminder', message: 'Your COVID-19 booster is due', date: '2026-05-13' },
    { id: 4, type: 'OUTBREAK', title: 'Cholera Alert', message: 'Cases reported in Eastern district', date: '2026-05-12', region: 'Eastern District' },
  ];

  const getIcon = (type) => {
    switch(type) {
      case 'OUTBREAK': return '🚨';
      case 'APPOINTMENT': return '📅';
      case 'VACCINATION': return '💉';
      default: return 'ℹ️';
    }
  };

  const getColor = (type) => {
    switch(type) {
      case 'OUTBREAK': return 'border-l-4 border-red-500 bg-red-50';
      case 'APPOINTMENT': return 'border-l-4 border-blue-500 bg-blue-50';
      case 'VACCINATION': return 'border-l-4 border-green-500 bg-green-50';
      default: return 'border-l-4 border-slate-500 bg-slate-50';
    }
  };

  return (
    <div className="space-y-6">
      <h1 className="text-2xl font-bold">Notifications & Alerts</h1>
      
      {mockNotifications.length === 0 ? (
        <Card>
          <div className="text-center py-8">
            <p className="text-slate-600">No notifications at this time.</p>
          </div>
        </Card>
      ) : (
        <div className="space-y-3">
          {mockNotifications.map(n => (
            <div key={n.id} className={`rounded-lg p-4 ${getColor(n.type)}`}>
              <div className="flex items-start gap-4">
                <span className="text-2xl">{getIcon(n.type)}</span>
                <div className="flex-1">
                  <h3 className="font-semibold text-slate-900">{n.title}</h3>
                  <p className="text-sm text-slate-700 mt-1">{n.message}</p>
                  <div className="flex items-center gap-4 mt-2 text-xs text-slate-600">
                    <span>📌 {n.date}</span>
                    {n.region && <span>📍 {n.region}</span>}
                    {n.nextDate && <span>📅 Next: {n.nextDate}</span>}
                  </div>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
