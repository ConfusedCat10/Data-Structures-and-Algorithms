//Mohammad Namar M. Dimalotang
package mp5;
import java.util.Scanner;
import java.lang.Math;

public class BinaryTree {
	
	public static void main(String[] args){
		    Scanner in = new Scanner(System.in);
		    String input;
		    
		    System.out.println("Enter an expression to be evaluated (*, +, -, /, ^): ");
		    input = in.nextLine();
		    
		    String postfix = infixToPostfix(input);
		    System.out.println("Pre-evaluation of the postfix expression: " + postfix );
		    System.out.println("Post-evaluation of the postfix expression: " + postFixEval(postfix));
		    
		      } 
		    static String infixToPostfix(String infixExp){
		 
		    LinkedStack op = new LinkedStack();
		    String exp = "";
		    for(int i = 0; i < infixExp.length(); ++i){
		      char c = infixExp.charAt(i);
		      if(Character.isDigit(c) || Character.isLetter(c))
		         exp += c;
		         
		        else if(c == '(')
		         op.push(c);
		        
		        else if(c == ')'){
		            while(!op.isEmpty() && !op.top().equals('('))            
		                      exp += op.pop();
		               
		               op.pop();
		  
		            }
		            else{
		               while(!op.isEmpty() && precOnStack((Character)op.top()) > preCurr(c))
		                  exp += op.pop();
		                  
		            
		             op.push(c);  
		            }
		         }
		            while(!op.isEmpty())
		               exp += op.pop();
		     
		            return exp;
		  
		        }
		             
		static int postFixEval(String infixExp){
		   LinkedStack op = new LinkedStack();
		   for(int i = 0; i < infixExp.length(); i++){
		      char c = infixExp.charAt(i);
		      
		         if(Character.isDigit(c)) {
		            op.push(c - '0');
		            }
		          else if(Character.isWhitespace(c)){
		            infixExp.substring(1);
		            }
		           
		           
		            else{

		              int first = (Integer)op.pop();
		              int second = (Integer)op.pop();
		          
		 
		               if(c == '*'){
		                  op.push(second * first);
		                  
		                  }             
		               if(c == '+'){
		                  op.push(second + first);
		                  
		                  }
		               if(c == '-'){
		                  op.push(second - first);
		                  
		                  }
		               if(c == '/'){
		                  op.push(second / first);
		                  
		                  }
		               if(c == '^'){
		                  Double d = Math.pow(second, first);
		                  Integer a = d.intValue();
		                  op.push(a);
		                  
		                  }
		 
		            }
		            
		        }
		        return (Integer)op.pop();
		         
		        }
		   
		//precedence on stack
		public static int precOnStack(char c){
		   if( c ==  '(')
		      return 0;
		      
		   //operations
		      else if(c == '^')
		         return 5;
		            
		      else if(c == '*')
		         return 4;
		                  
		      else if (c == '/')
		         return 4;
		                        
		      else if(c == '%')
		         return 4;
		                           
		      else if(c == '+')
		         return 2;
		                                 
		      else if(c == '-')
		         return 2;
		         
		         
		         return c;
		 
		}
		public static int preCurr(char c){
		 
		   if( c ==  '(')
		      return 100;
		      
		      else if(c == '^')
		         return 6;
		            
		      else if(c == '*')
		         return 3;
		                  
		      else if (c == '/')
		         return 3;
		                        
		      else if(c == '%')
		         return 3;
		                           
		      else if(c == '+')
		         return 1;
		                                 
		      else if(c == '-')
		         return 1;
		         
		         
		         return c; 
		 
		}    
		 
		static class LinkedStack {
		        private class Node {
		                private Object data;
		                private Node next;
		                public Node(Object e, Node n) {
		                        this.data = e;
		                        this.next = n;
		                }
		        }
		        
		  protected Node top;
		  protected int size;
		  public LinkedStack() {        
		    this.top = null;
		    this.size = 0;
		  }
		  public int size() { return size; }
		  
		  public boolean isEmpty() {
		    if (top == null) return true;
		    return false;
		  }
		  public void push(Object elem) {
		    Node v = new Node(elem, top);      
		    this.top = v;                        
		    this.size++;
		  }
		  public Object top() throws EmptyStackException {
		    if (isEmpty()) 
		                    throw new EmptyStackException("Stack is empty.");
		    return top.data;
		  }
		  public Object pop() throws EmptyStackException {
		    if (isEmpty()) 
		            throw new EmptyStackException("Stack is empty.");
		    
		    Object temp = top.data;
		    this.top = top.next;        
		    this.size--;
		    return temp;
		  }
		}
		public static class EmptyStackException extends RuntimeException {  
		  public EmptyStackException(String err) {
		    super(err);
		  }
		}
		 
		 
}