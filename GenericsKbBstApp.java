import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class GenericsKbBSTApp
{
    public static void main(String[] args)
    {
            /* String[] terms = new String[100000];
            String[] sentences = new String[100000];
            double[] scores = new double[100000]; */


        BST bst = new BST();


        String[] current_line;
        Scanner key = new Scanner(System.in);
        int answer;
        Scanner base;
        do
        {
            System.out.println("Choose an action from the menu:");
            System.out.println("1. Load a knowledge base from a file");
            System.out.println("2. Add a new statement to the knowledge base");
            System.out.println("3. Search for an item in the knowledge base by term");
            System.out.println("4. Search for an item in the knowledge base by term and sentence");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");
            answer = Integer.parseInt(key.nextLine());

            switch(answer)
            {
                case 1:
                    System.out.println("Enter file name: ");
                    try
                    {
                        base = new Scanner(new FileInputStream(key.nextLine()));
                        System.out.println("Knowledge base loaded successfully.");

                    }
                    catch (FileNotFoundException e)
                    {
                        System.out.println("File not found");
                        break;
                    }
                    while (base.hasNextLine())
                    {
                        current_line = base.nextLine().split("\t");

                        /*    terms[size] = current_line[0];
                            sentences[size] = current_line[1];
                            scores[size] = Double.parseDouble(current_line[2]);*/



                        Data data = new Data(current_line[0], current_line[1], Double.parseDouble(current_line[2]));
                        bst.insert(data);
                    }
                    System.out.println();
                    break;

                case 2:
                    if (bst.root==null)
                    {
                        System.out.println("Knowledge base not loaded. Please load knowledge base first before doing anything else");
                        System.out.println();
                        break;
                    }
                    System.out.print("Enter the term: ");
                    String term = key.nextLine();
                    System.out.print("Enter the statement: ");
                    String statement = key.nextLine();
                    System.out.print("Enter the confidence score: ");
                    double score = Double.parseDouble(key.nextLine());

                    if (score < 0 || score > 1)
                    {
                        System.out.println("Confidence score must be between 0 and 1. Please try again.");
                        break;
                    }

                    Node ResultNode = bst.find(new Data(term,statement,score));
                    if (ResultNode == null)
                    {
                        bst.insert(new Data(term,statement,score));
                        System.out.println("Statement for term \"" + term + "\" has been added.");
                    }
                    else if (ResultNode.data.getConfidence() > score)
                    {
                        System.out.println(" Statement for term \"" + term + "\" already has the highest confidence score available, no changes have been made to knowledge base");
                    }
                    else
                    {
                        ResultNode.data.setStatement(statement);
                        ResultNode.data.setScore(score);
                        System.out.println("Statement for term \"" + term + "\" has been updated.");
                    }

                       /* boolean found = false;

                        int index = 0;
                        for (int i = 0; i < size; i++)
                        {
                            if (term.equals(terms[i]))
                            {
                                found = true;
                                index = i;
                                break;
                            }
                        }

                        if ((found) && (score > scores[index]))
                        {
                            terms[index] = term;
                            sentences[index] = statement;
                            scores[index] = score;
                            System.out.println(" Statement for term "+ term +" has been updated.");
                        }
                        else
                        {
                            System.out.println("Statement not found or current confidence score is higher, Please try again");
                        } */
                    System.out.println();
                    break;

                case 3:
                    if (bst.root==null)
                    {
                        System.out.println("Knowledge base not loaded. Please load knowledge base first before doing anything else");
                        System.out.println();
                        break;
                    }
                    System.out.print("Enter the term to search: ");
                    term = key.nextLine();
                    ResultNode = bst.find(new Data(term,null,0));
                    if (ResultNode == null)
                    {
                        System.out.println("Term \"" + term + "\" not found, please try again");
                    }
                    else
                    {
                        System.out.println("Statement found: \"" + ResultNode.data.getStatement() + "\" (Confidence score: " + ResultNode.data.getConfidence() + ").");
                    }



                       /* int index1 = 0;
                        boolean found1 = false;
                        System.out.print("Enter the term to search: ");
                        String term1 = key.nextLine();
                        System.out.println();
                        for (int i = 0; i < size; i++)
                        {
                            if (term1.equals(terms[i]))
                            {
                                found1 = true;
                                index1 = i;
                                break;
                            }
                        }

                        if (found1)
                        {
                            System.out.println("Statement found: " + sentences[index1] + ". (Confidence score: " + scores[index1] + ")");
                            System.out.println();
                        }
                        else
                        {
                            System.out.println("Statement not found. Please try again");
                        } */
                    System.out.println();
                    break;

                case 4:
                    if (bst.root==null)
                    {
                        System.out.println("Knowledge base not loaded. Please load knowledge base first before doing anything else");
                        System.out.println();
                        break;
                    }

                    System.out.print("Enter the term: ");
                    term = key.nextLine();
                    System.out.println( "Enter the statement to search for: ");
                    statement = key.nextLine();
                    System.out.println();
                    ResultNode = bst.find(new Data(term,statement,0));
                    if (ResultNode == null)
                    {
                        System.out.println("Term \"" + term + "\" not found, please try again");
                    }
                    else if (ResultNode.data.getStatement().equals(statement))
                    {
                        System.out.println(" The statement was found and has a confidence score of " + ResultNode.data.getConfidence() + ".");
                    }
                    else
                    {
                        System.out.println("Term \"" + term + "\" was found, but the statement \"" + statement + "\" was not found. Please try again.");
                    }

                        /* int index2 = 0;
                        boolean found2 = false;
                        System.out.print("Enter the term: ");
                        String term2 = key.nextLine();
                        System.out.print("Enter the statement to search for: ");
                        String sentence1 = key.nextLine();
                        System.out.println();
                        for (int i = 0; i < size; i++)
                        {
                            if (term2.equals(terms[i]) && (sentence1.equals(sentences[i])))
                            {
                                found2 = true;
                                index2 = i;
                                break;
                            }
                        }
                        if (found2)
                        {
                            System.out.println("The statement was found and has a confidence score of " + scores[index2]);
                        }
                        else
                        {
                            System.out.println("Statement not found. Please try again");
                        } */
                    System.out.println();
                    break;

                default:
                    System.out.println("Thank you and goodbye");
                    answer = 5;
            }

        } while (answer !=  5);
        System.exit(0);
    }

}


