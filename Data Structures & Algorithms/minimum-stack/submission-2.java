class MinStack 
{
    public node first;

    public MinStack() 
    {
        this.first = null;  
    }
    
    public void push(int val)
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
    }
    
    public void pop() 
    {
        if(first == null)
        {
            return;
        }
        else if(first.next == null)
        {
            first = null;
        }
        else
        {
            node temp = first;

            while(temp.next.next != null)
            {
                temp = temp.next;
            }

            temp.next = null;
        }
    }
    
    public int top() 
    {
        node temp = first;

        while(temp.next != null)
        {
            temp = temp.next;
        }

        return temp.data;
    }
    
    public int getMin()
    {
        node temp = first;
        int min = temp.data;

        while(temp != null)
        {
            if(temp.data < min)
            {
                min = temp.data;
            }

            temp = temp.next;
        }

        return min;
    }
}

class node
{
    public int data;
    public node next;

    public node(int no)
    {
        this.data = no;
        this.next = null;
    }
}
