class LinkList
{   
    private Node first; // reference to the first node in the list
    private Node current; // reference to the current node
    private Node last; // reference to the last node

    public LinkList() //default constructor
    {
        first = null;
        last = null;
        current = null;
    }

    public boolean isEmpty()
    {
        return (first==null);
    }

    public void insertAtFront(Object insertItem) //insertAtFirst
    {
        Node newNode = new Node(insertItem);
        if (isEmpty()) //the first node insert at Front in LinkList
        { first = newNode;
            last = newNode;
        }
        else 
        {
            newNode.next = first;
            first = newNode;
        }
    }

    public void insertAtBack(Object insertItem)//inserAtLast
    {
        Node newNode = new Node(insertItem);
        if (isEmpty())//the first node insert at Back in LinkList
        { first = newNode;
            last = newNode;
        }
        else
        {
            last.next = newNode;
            last = newNode;

        } 
    }

    public Object removeFromFront() //removeAtFirst
    {
        Object removeItem = null;
        if (isEmpty())//Linklist is empty
        {
            return removeItem;
        }
        removeItem = first.data; //Linklist is NOT empty
        if ( first == last) //LinkList just only have ONE node
        {
            first = null;
            last = null;
        }
        else //LinkList has more than one node
            first = first.next;
        return removeItem;
    }

    public Object removeFromBack()
    {
        Object removeItem = null;
        if (isEmpty()) //Linklist is empty
        {
            return removeItem;
        }
        removeItem = last.data; //Linklist is NOT empty
        if ( first == last) //LinkList just only have ONE node
        {
            first = null;
            last = null;
        }
        else //LinkList has more than one node
        {
            current = first;
            while (current.next != last)
                current = current.next;
            last = current;
            last.next = null;
        }
        return removeItem;
    }

    public Object getFirst()
    {
        if (isEmpty()) //Linklist is empty
            return null;
        else //Linklist is NOT empty
        {
            current = first;
            return current.data;
        }
    }

    public Object getNext()
    {
        if (current == last) //current is at the Last node
            return null;
        else //if current is NOT at the Last node
        {
            current = current.next;
            return current.data;
        }
    }
}