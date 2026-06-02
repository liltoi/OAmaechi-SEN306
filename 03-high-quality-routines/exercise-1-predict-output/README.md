# Exercise 1: Predict the Output

## Snippet A

```cpp
void f(int a, int &b) { a = 2; b = 3; }
int x = 1, y = 1;
f(x, y);
print(x, y);
```

Output:

```text
x = 1, y = 3
```

Reason: `a` is passed by value, so changing it does not affect `x`. `b` is passed by reference, so changing it updates `y`.

## Snippet B

```c
void g(int *p, int q) { *p = 10; q = 20; }
int m = 5, n = 5;
g(&m, n);
```

Output:

```text
m = 10, n = 5
```

Reason: `p` points to `m`, so `*p = 10` changes `m`. `q` is a copy of `n`, so `n` is unchanged.

## Snippet C

```text
procedure h(c: IN OUT Integer, d: IN OUT Integer)
begin
    c := c + 1;
    d := d + 1;
end;

a := 2; b := 2;
h(a, a);
print a, b;
```

Output under value-result:

```text
a = 3, b = 2
```

Reason: both formal parameters receive separate copies of `a`'s initial value, `2`. Each copy becomes `3`, then the copy-out writes `3` back to `a`. `b` is never passed.

## Snippet D

```python
def modify(lst, num):
    lst.append(4)
    num = 100

my_list = [1, 2, 3]
x = 7
modify(my_list, x)
print(my_list, x)
```

Output:

```text
[1, 2, 3, 4] 7
```

Reason: the list object is mutated, but assigning `num = 100` only rebinds the local parameter.

