class pattern 
{void main ()
    { int i,j,k;
        for( i=1; i<=5;i++)
        {
            for( j=4; j>=i; j--)
            {
                System.out.print(" ");
            }
            for( k=i; k>=1; k--)
            { 
                System.out.print(k);
            }
             System.out.println();
        }
    }
}