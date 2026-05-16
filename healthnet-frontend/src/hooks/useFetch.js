import { useEffect, useState } from 'react';
export default function useFetch(fn, deps=[]){
  const [data,setData]=useState(null);
  const [loading,setLoading]=useState(true);
  const [error,setError]=useState(null);
  useEffect(()=>{ let alive=true; setLoading(true);
    fn().then(r=>alive&&setData(r.data)).catch(e=>alive&&setError(e)).finally(()=>alive&&setLoading(false));
    return ()=>{alive=false};
  // eslint-disable-next-line
  }, deps);
  return { data, loading, error };
}
