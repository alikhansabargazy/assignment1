# Assignment 1 — Review and discussion

## 1. Dynamic array

1. Size counts stored values. Capacity counts allocated slots. After growth or removal, some slots can be unused.
2. Allocate 16 slots, copy the eight values in order, and insert the ninth. Copying takes O(n) time.
3. Doubling spreads copies over increasingly many appends. Growing by one copies 1 + 2 + … + (n − 1) values across n appends, costing Θ(n²).
4. Indexed access takes O(1). Front insertion and middle deletion shift a suffix in O(n). Appending takes amortized O(1) and worst-case O(n). Linear search takes O(n) in the worst case.
5. With doubling, the total number of copied elements is a geometric sum below 2n for n appends from empty. Adding n writes gives O(n) total work.
6. Memory for the backing array depends on capacity. Spare slots reduce allocations but occupy memory even after deletions.
7. Keep a prefix of distinct values. Scan it for each incoming value and write a new value at the prefix boundary only if absent. This preserves first occurrences in O(n²) worst-case time and O(1) extra space.

## 2. Sorted set

1. A set records membership. Repeating a value or changing insertion order leaves membership unchanged.
2. Sorting enables binary search, constant-time access to both extremes and linear merges. Updates may shift O(n) values.
3. Compare the middle value with the target. Discard the left half including the midpoint if smaller, otherwise retain the midpoint as a possible lower bound and search left. Check equality at the resulting position. This takes O(log n). Without ordering, either half could contain the target.
4. Shift 17 and 12 one slot right and place 10 at index 3. Inserting a new minimum shifts all n values, so worst-case insertion is O(n).
5. The union is {1, 3, 4, 5, 7, 8, 9}. The intersection is {3, 5, 9}. A − B contains only values exclusive to A, {1, 7}. The symmetric difference includes values exclusive to either side, {1, 4, 7, 8}.
6. Advance the pointer at the smaller value. On equality, emit once and advance both. This costs O(n + m). Searching the larger set separately for each of k values in the smaller one costs O(k log(max(n, m))) and can help when k is tiny.
7. An unsorted array uses compact storage but needs O(n) search, duplicate checking and removal by value. A sorted linked list also needs O(n) traversal for these operations and a link per node. Splicing after a known predecessor takes O(1). A hash table uses extra buckets and offers expected O(1) search, insertion and deletion with O(n) worst cases.

## 3. Singly linked list

1. Each node stores an integer and a reference to its successor. The last reference is null.
2. An array has O(1) indexing, O(n) front insertion and amortized O(1) append. Deletion can shift O(n) values. A list has O(n) indexing, O(1) front insertion and O(1) append with a tail. Removing after a known predecessor takes O(1). Lists pay for per-node references and objects, arrays for spare slots.
3. Find 20, set the new node's next to the old successor 30, then point 20 to 25. Saving the successor first keeps the suffix reachable.
4. Set the link from 20 to the successor of 30, namely 40. For a head deletion advance head. For a tail deletion update tail to the predecessor. Clear both references when the list becomes empty.
5. Save next, redirect current.next to previous, then advance previous and current. The saved reference keeps the unprocessed suffix reachable. The old head becomes the tail and the final previous becomes the head. Time is O(n), extra space O(1).
6. With only head, reading the first node and prepending take O(1). Reading index i takes O(i + 1). Reading the last node, appending and removing the last node take O(n). A tail speeds up the first two of those three operations.
7. An incorrect predecessor link can leave the removed node reachable or lose the suffix. A detached node retaining next can keep other nodes alive if referenced elsewhere. A link back to an earlier node creates a cycle and traversal may never reach null.

## 4. Circular deque

1. A FIFO queue inserts at the back and removes from the front. A deque also inserts at the front and removes from the back, with inspection at both ends.
2. Wrapping reuses slots freed at the front without shifting the remaining values.
3. The physical index is (6 + 3) mod 8 = 1. Taking the remainder maps logical offsets into the array.
4. Grow first if full. To prepend, move front back one slot with wrap-around and write there. To append, write at (front + size) mod capacity. Increment size after insertion. To remove, read the corresponding end and decrement size. Only front removal advances front.
5. After slot 5 comes (5 + 1) mod 6 = 0. If full, grow before writing to avoid overwriting a live value.
6. A larger modulus changes where the logical sequence wraps. Copy old slot (front + i) mod oldCapacity to new slot i for each logical index, then reset front to zero.
7. End operations normally touch a fixed number of slots. Removal and inspection take O(1). Growth costs O(n), so doubling makes insertion amortized O(1).

## 5. Stacks and queues

1. LIFO removes the newest item first, as in undo history and function calls. FIFO removes the oldest first, as in a print queue and a ticket line.
2. Use the array end as the top. Push takes amortized O(1), with O(n) growth. Pop takes O(1).
3. Enqueue at tail and dequeue at head, both in O(1). Without tail, finding the append position takes O(n).
4. Push the new item into Q2, move Q1 into Q2 in order and swap references. Push takes O(n). Pop dequeues from Q1 in O(1).
5. Enqueue pushes onto S1. When S2 is empty, move all of S1 into S2 to expose the oldest item. Dequeue pops S2. Leave older items there until exhausted so new arrivals stay behind them.
6. Each item crosses stacks at most once. One incoming push, one transfer and one outgoing pop give constant amortized work per item, including amortized array growth.
7. The array stack uses contiguous storage and occasionally copies it. The linked queue gives constant-time end operations at the cost of node allocation. The two-queue stack moves all existing items on push. The two-stack queue has amortized constant-time operations but a single peek or dequeue can trigger a linear transfer.
