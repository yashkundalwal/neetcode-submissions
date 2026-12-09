class LinkedList {
    public node first;
    public int iCount;

    public LinkedList() 
    {
        first = null;
    }

    public int get(int index) 
    {
        node temp = first;

        int count = 0;

        if(index < 0 || index >= iCount)
        {
            return -1;
        }

        while(count != index)
        {
            temp = temp.next;
            count++;
        }

        return temp.data;    
    }

    public void insertHead(int val) 
    {
        node newn = new node(val);

        if(first == null)
        {
            first = newn;
        }
        else
        {
            newn.next = first;
            first = newn;
        }

        iCount++;    
    }

    public void insertTail(int val) 
    {
        node newn = new node(val);

        if(first == null)
        {
            first = newn;
        }
        else
        {
            node temp = first;
            while(temp.next != null)
            {
                temp = temp.next;
            }

            temp.next = newn;
        } 

        iCount++;
    }

    public boolean remove(int index) 
    {
        boolean bFlag = false;
        node temp = first;

        if(index < 0 || index >= iCount)
        {
        return false;
        }

        if(first == null)
        {
            return false;
        }    
        else if(first.next == null && index == 0)
        {
            first = null;
            bFlag = true;
        }
        else if(index == 0)
        {
            first = first.next;
            temp.next = null;
            bFlag = true;

        }
        else if(index == iCount - 1)
        {
            while(temp.next.next != null)
            {
                temp = temp.next;
            }
            temp.next = null;
            bFlag = true;
        }
        else
        {
            for(int i = 0 ; i < index -1 ; i++)
            {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            bFlag = true;
        }

        iCount--; 

        return bFlag;   
    }

    public ArrayList<Integer> getValues() 
    {
        node temp = first;
        ArrayList<Integer> list = new ArrayList<>();

        while(temp != null)
        {
            list.add(temp.data);
            temp = temp.next;
        }

        return list;
    }
}

class node
{
    public int data;
    public node next;

    public node(int data)
    {
        this.data = data;
        this.next = null;
    }
}

