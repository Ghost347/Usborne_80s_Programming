using System;

class Program
{
    static int print_column = 0;
    static int I = 0;
    static int R = 0;
    static char R_str = (char)0;
    static int RESULT = 0;
    static int S = 0;

    static void Main()
    {
        print_column = 0;
        I = 0;
        int J = 0;
        R = 0;
        R_str = (char)0;
        RESULT = 0;
        Console.WriteLine("BUG EYES");
        S = 0;
        for (int T = 1; T <= 10; T++)
        {
            // line 40
            MainGame();
            // line 160
        }
        Console.WriteLine(string.Concat("YOU BLASTED ", S, " BUGS"));
        print_column = 0;
        Environment.Exit(0);
    }

    // MAIN GAME
    static void MainGame()
    {
        GameStart();
        GameTest();
    }

    // GAME START
    static void GameStart()
    {
        R = Random.Shared.Next(1, 5);
        Console.Clear();
        print_column = 0;
        System.Threading.Thread.Sleep((int)((Random.Shared.NextDouble() * 30 + 20)));
        Position();
        Console.WriteLine("OO");
        print_column = 0;
    }

    // POSITION
    static void Position()
    {
        switch (R)
        {
            case 1:
                TopLeft();
                break;
            case 2:
                TopRight();
                break;
            case 3:
                BottomRight();
                break;
            case 4:
                BottomLeft();
                break;
        }
    }

    // TOP LEFT
    static void TopLeft()
    {
        Console.Clear();
        print_column = 0;
    }

    // TOP RIGHT
    static void TopRight()
    {
        Console.Clear();
        print_column = 0;
        Right();
    }

    // BOTTOM LEFT
    static void BottomLeft()
    {
        Console.Clear();
        print_column = 0;
        Down();
    }

    // BOTTOM RIGHT
    static void BottomRight()
    {
        Console.Clear();
        print_column = 0;
        Down();
        Right();
    }

    // RIGHT
    static void Right()
    {
        if (print_column >= 70)
        {
            Console.WriteLine();
            print_column = 0;
        }
        Console.Write(new string(' ', Math.Max(0, (int)(69 - print_column))));
        print_column = 69;
    }

    // DOWN
    static void Down()
    {
        for (I = 1; I <= 20; I++)
        {
            // line 830
            Console.WriteLine();
            print_column = 0;
            // line 840
        }
    }

    // GAME TEST
    static void GameTest()
    {
        GetKey();
        if (RESULT == (R))
        {
            Hit();
        }
        else
        {
            Missed();
        }
    }

    // GET KEY
    static void GetKey()
    {
        for (I = 1; I <= 100000; I++)
        {
            // line 10420
            R_str = '\0';
            if (Console.KeyAvailable)
            {
                R_str = Console.ReadKey(true).KeyChar;
            }
            // line 10430
            if (R_str != ('\0'))
            {
                break;
            }
            // line 10440
            System.Threading.Thread.Sleep((int)(10));
            // line 10460
        }
        RESULT = (int)(R_str) - 48;
    }

    // HIT
    static void Hit()
    {
        Position();
        Console.WriteLine("*");
        print_column = 0;
        S = S + 1;
        Wait();
    }

    // MISSED
    static void Missed()
    {
        Position();
        Console.WriteLine("||");
        print_column = 0;
        Wait();
        Position();
        Console.WriteLine("MISSED");
        print_column = 0;
    }

    // WAIT
    static void Wait()
    {
        System.Threading.Thread.Sleep((int)(500));
    }

}
