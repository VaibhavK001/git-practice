#include <stdio.h>

int main()
{
    int number = 1221;
    int temp = number;
    int rev = 0;
    while (temp > 0)
    {

        int digit = temp % 10;
        rev = rev * 10 + digit;
        temp = temp / 10;
    }
    if (number == rev)
    {
        printf("Number is palindrome");
    }
    else
    {
        printf("Number is not palindrome");
    }

    return 0;
}