/**
 * 
 */
package org.halfcup.hegel4j.core;

/**
 * @author Stas Pozdnyakov
 *
 */
public class ExpressionValidator {
	
	protected boolean isSwitch(double value,double threshold,CmpOperation cmpType){
		boolean isSwitch = false;
		switch(cmpType){
	    case EQUALS:
	    	isSwitch = value == threshold;
	    	break;
	    case NOT_EQUALS:
	    	isSwitch = value != threshold;
	    	break;
	    case GREATER:
	    	isSwitch = value > threshold;
	    	break;
	    case GREATER_OR_EQ:
	    	isSwitch = value >= threshold;
	    	break;
	    case LESS:
	    	isSwitch = value < threshold;
	    	break;
	    case LESS_OR_EQ:
	    	isSwitch = value <= threshold;
	    	break;
		}
		return isSwitch;
	}
	
	public boolean validate(String expr,Object value){
		String thresholdStr = "";
		CmpOperation cmpType = null;
		if(expr.startsWith(">")){
			thresholdStr = expr.substring(1);
			if(thresholdStr.startsWith("=")){
				cmpType = CmpOperation.GREATER_OR_EQ;
				thresholdStr = thresholdStr.substring(1);
			}
			cmpType = CmpOperation.GREATER;
		}else if(expr.startsWith("<")){
			thresholdStr = expr.substring(1);
			if(thresholdStr.startsWith("=")){
				thresholdStr = thresholdStr.substring(1);
				cmpType = CmpOperation.LESS_OR_EQ;
			}
			cmpType = CmpOperation.LESS;
		}else if(expr.startsWith("!=")){
			thresholdStr = expr.substring(2);
			cmpType = CmpOperation.NOT_EQUALS;
		}else if(expr.startsWith("==")){
			thresholdStr = expr.substring(2);
			cmpType = CmpOperation.EQUALS;
		}else{
			throw new IllegalArgumentException("Wrong expression statement!");
		}
		
		return isSwitch(Double.parseDouble(value.toString()),Double.parseDouble(thresholdStr), cmpType);
	}
	
	
	
	
}
