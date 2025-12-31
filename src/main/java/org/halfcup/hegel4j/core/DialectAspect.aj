/**
 * 
 */
package org.halfcup.hegel4j.core;



/**
 * @author Stas Pozdnyakov
 *
 */
public aspect DialectAspect {

	pointcut setter(Object p): call(void *.set*(*)) && target(p);
	
	pointcut constructorCall() : call(*.new(..))&&!call(java..*.new(..))&&!call(org.halfcup.*..new(..))&&!call(net.sf.cglib.*..new(..));
	
	Object around():constructorCall(){
//		String className = thisJoinPointStaticPart.getSignature().getDeclaringType().getName();
		Object resultObj =  proceed();
		//trying to find out if class contains dialectic variables
		DProxy.analizeDialectic(resultObj.getClass());
		//if contains, create a proxy
		if(DVarContainer.getInstance().contains(resultObj.getClass())){
			return DProxy.newInstance(resultObj.getClass(),thisJoinPoint.getArgs(),resultObj);
		}else{
			return resultObj;
		}
	}

}
