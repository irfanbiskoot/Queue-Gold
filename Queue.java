public class Queue extends LinkList
{
    public Queue() 
    {
    }

    public void enqueue(Object insertItem)
    {
        insertAtBack(insertItem);
    }

    public Object dequeue() 
    {
        return removeFromFront();
    }
    
    public boolean isEmpty()
    {
    return super.isEmpty(); // or define it directly here
    }
}