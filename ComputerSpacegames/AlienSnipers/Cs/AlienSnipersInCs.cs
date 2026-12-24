using System;

class Program
{
    static void Main()
    {
        Console.Clear();
        Console.WriteLine("ALIEN SNIPERS");
        Console.WriteLine();
        Console.WriteLine("DIFFICULTY (1-10)");
        int D;
        while (true)
        {
            {
                D = Convert.ToInt32(Console.ReadLine());
            }
            // line 60
            if (!(D < 1 || D > 10))
            {
                break;
            }
        }
        int S = 0;
        char I_str = ' ';
        for (int G = 1; G <= 10; G++)
        {
            // line 81
            int RANGES = 26 - D;
            // line 90
            char L_str = (char)(Random.Shared.Next(65, RANGES + 65));
            // line 100
            int N = Random.Shared.Next(1, D + 1);
            char result = (char)(L_str + N);

            // line 110
            Console.Clear();
            // line 120
            Console.WriteLine();
            // line 130
            Console.WriteLine(string.Join(" ", L_str, N));
            // line 140
            bool exit_to_190 = false;
            for (int I = 1; I <= 2000000 + D * 5; I++)
            {
                // line 150
                I_str = '\0';
                if (Console.KeyAvailable)
                {
                    I_str = Console.ReadKey(true).KeyChar;
                    break;
                }
                // line 170
            }

            // line 180
            if (I_str == result)
            {
                S = S + 1;
            }
            // line 200
        }
        Console.WriteLine(string.Join(" ", "YOU HIT ", S, "/10"));
        Environment.Exit(0);
    }
}
