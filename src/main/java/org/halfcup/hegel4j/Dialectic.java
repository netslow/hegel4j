/**
 * 
 */
package org.halfcup.hegel4j;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.halfcup.hegel4j.factory.SimpleObjectTransformer;

/**
 * <b>Target</b> - is a target class which object will be transformed to.<br/>
 * <p> 
 * <b>Expr</b> - expression. Expression format is &lt;compare&gt;&lt;value&gt;.<br/>
 * Compare values are:
 *  <,<=,==,>=,>,!= <br/>
 * Value - numerical value one of the supported types:<br/>
 * long,int,float,double<br/>
 * For example: "<=0" , ">5.3" , "!=31415"
 * </p>
 * <p>
 * <b>Transformer</b> - custom transformer class which should implements interface {@link org.halfcup.hegel4j.factory.ObjectTransformer}.
 * </p>
 * Example:
 * <pre>
 * public class Ice implements Substance{
 *  &#64;Dialectic(expr=">0",target=Water.class)
 *  private int temp;
 *  public int getTemp() {
 *   return temp;
 *  }
 *  public void setTemp(int temp) {
 *   this.temp = temp;
 *  }
 *  &#64;Override
 *  public String getState() {
 *   return Substance.SOLID;
 *  }
 * }
 * </pre>
 * 
 * @author Stas Pozdnyakov
 */
@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Dialectic {	
	Class target();
	String expr();
	Class transformer() default SimpleObjectTransformer.class;
}
