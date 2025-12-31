/**
 * 
 */
package org.halfcup.hegel4j.core;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.halfcup.hegel4j.Dialectic;

/**
 * @author Stas Pozdnyakov
 *
 */
public class DVarContainer {
	
//	private List<AnnotationEntry> annotations = new ArrayList<AnnotationEntry>();
	
	private Map<Class,List<AnnotationEntry>> annotForClass = new HashMap<Class, List<AnnotationEntry>>();
	
	private static DVarContainer instance;
	
	private DVarContainer(){
		//default private constructor
	}
	
	public static DVarContainer getInstance(){
		if(instance==null){
			instance = new DVarContainer();
		}
		return instance;
	}
	/*
	public Dialectic getAnnotation(Class clazz,String fieldName){
		for(AnnotationEntry entry:annotations){
			if(entry.getClazz().equals(clazz) && entry.getField().getName().equalsIgnoreCase(fieldName)){
				return entry.getAnnt();
			}
		}
		return null;
	}
	
	public void add(Class clazz,Field field,Dialectic annt){
		synchronized (annotations) {
			annotations.add(new AnnotationEntry(clazz, annt, field));
		}
	}
	
	public boolean contains(Class clazz){
		for(AnnotationEntry entry:annotations){
			if(entry.getClazz().equals(clazz)){
				return true;
			}
		}
		return false;
	}
	*/
	
	public List<Dialectic> getAnnotation(Class clazz,String fieldName){
		List<AnnotationEntry> annotations = annotForClass.get(clazz);
		List<Dialectic> resultList = new ArrayList<Dialectic>();
		if(annotations!=null){
			for(AnnotationEntry entry:annotations){
				if(entry.getClazz().equals(clazz) && entry.getField().getName().equalsIgnoreCase(fieldName)){
					resultList.add(entry.getAnnt());
				}
			}
		}
		return resultList;
	}
	
	public void add(Class clazz,Field field,Dialectic annt){
		synchronized (annotForClass) {
			List<AnnotationEntry> annotations = annotForClass.get(clazz);
			if(annotations==null){
				annotations = new ArrayList<AnnotationEntry>();
			}
			annotations.add(new AnnotationEntry(clazz, annt, field));
			annotForClass.put(clazz, annotations);
		}
	}
	
	public boolean contains(Class clazz){
		return annotForClass.get(clazz)!=null;
	}
}
