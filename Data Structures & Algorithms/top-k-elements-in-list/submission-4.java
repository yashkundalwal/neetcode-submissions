class Solution 
{
    public int[] topKFrequent(int[] nums, int k) 
    {
        HashMap<Integer, Integer> hobj = new HashMap<>();
        TreeMap<Integer, ArrayList<Integer>> tobj = new TreeMap<>(Collections.reverseOrder());
        int Arr[] = new int[k];
        int count = 0;

        for(int i : nums)
        {
            if(hobj.containsKey(i))
            {
                int iCnt = hobj.get(i);
                hobj.replace(i, iCnt + 1);
            }
            else
            {
                hobj.put(i,1);
            }
        }

        for(Map.Entry<Integer, Integer> m : hobj.entrySet())
        {
            int Value = m.getKey();
            int Frequency = m.getValue();

            tobj.putIfAbsent(Frequency, new ArrayList<>());
            tobj.get(Frequency).add(Value);
        }

        for(ArrayList<Integer> list : tobj.values())
        {
            for(int j : list)
            {
                if(count >= k)
                {
                    break;
                }

                Arr[count] = j;
                count++;
            }

            if(count >= k)
            {
                break;
            }
        }

        return Arr;
    }
}
