# Definition for singly-linked list.
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class Solution:
    def addTwoNumbers(self, l1: ListNode | None, l2: ListNode | None) -> ListNode | None:
        """
        Add two numbers represented as linked lists in reverse order.
        
        Args:
            l1: First linked list representing a number in reverse order
            l2: Second linked list representing a number in reverse order
            
        Returns:
            Linked list representing the sum in reverse order
        """
        # Create a dummy head node for the result
        dummy = ListNode(0)
        current = dummy
        carry = 0
        
        # Traverse both lists simultaneously
        while l1 or l2 or carry:
            # Get values from the lists (0 if list is exhausted)
            val1 = l1.val if l1 else 0
            val2 = l2.val if l2 else 0
            
            # Calculate sum and carry
            total = val1 + val2 + carry
            carry = total // 10
            digit = total % 10
            
            # Create new node with the digit
            current.next = ListNode(digit)
            current = current.next
            
            # Move to next nodes if available
            if l1:
                l1 = l1.next
            if l2:
                l2 = l2.next
        
        return dummy.next

def create_linked_list(values):
    """Helper function to create a linked list from a list of values."""
    if not values:
        return None
    
    head = ListNode(values[0])
    current = head
    
    for val in values[1:]:
        current.next = ListNode(val)
        current = current.next
    
    return head

def linked_list_to_list(head):
    """Helper function to convert linked list to a list for easy printing."""
    result = []
    current = head
    while current:
        result.append(current.val)
        current = current.next
    return result

# Test cases
def test_add_two_numbers():
    solution = Solution()
    
    # Test Case 1: [2,4,3] + [5,6,4] = [7,0,8]
    l1 = create_linked_list([2, 4, 3])
    l2 = create_linked_list([5, 6, 4])
    result = solution.addTwoNumbers(l1, l2)
    print(f"Test 1: {linked_list_to_list(l1)} + {linked_list_to_list(l2)} = {linked_list_to_list(result)}")
    print(f"Expected: [7, 0, 8]")
    print()
    
    # Test Case 2: [0] + [0] = [0]
    l1 = create_linked_list([0])
    l2 = create_linked_list([0])
    result = solution.addTwoNumbers(l1, l2)
    print(f"Test 2: {linked_list_to_list(l1)} + {linked_list_to_list(l2)} = {linked_list_to_list(result)}")
    print(f"Expected: [0]")
    print()
    
    # Test Case 3: [9,9,9,9,9,9,9] + [9,9,9,9] = [8,9,9,9,0,0,0,1]
    l1 = create_linked_list([9, 9, 9, 9, 9, 9, 9])
    l2 = create_linked_list([9, 9, 9, 9])
    result = solution.addTwoNumbers(l1, l2)
    print(f"Test 3: {linked_list_to_list(l1)} + {linked_list_to_list(l2)} = {linked_list_to_list(result)}")
    print(f"Expected: [8, 9, 9, 9, 0, 0, 0, 1]")
    print()
    
    # Additional test case: [1,2,3] + [4,5] = [5,7,3]
    l1 = create_linked_list([1, 2, 3])
    l2 = create_linked_list([4, 5])
    result = solution.addTwoNumbers(l1, l2)
    print(f"Test 4: {linked_list_to_list(l1)} + {linked_list_to_list(l2)} = {linked_list_to_list(result)}")
    print(f"Expected: [5, 7, 3]")

if __name__ == "__main__":
    test_add_two_numbers() 