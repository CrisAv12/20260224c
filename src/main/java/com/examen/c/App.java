package com.examen.c;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Arrays;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.examen.c.HibernateUtil;
import com.examen.c.Models.Operador;
import com.examen.c.Models.OperadorDetalle;
import com.examen.c.Models.Revision;
import com.examen.c.Models.Tecnico;
import com.examen.c.Models.Vehiculo;

public class App {
  public static void main(String[] args) {
	  
	  
	  // PREGUNTA 1: A. MOSTRAR LOS 3 VEHICULOS MAS NUEVOS
	  obtenerVehiculosNuevos();
	  
	  // PREGUNTA 2: B. MOSTRAR TECNICOS ORDENADOS DESCENDENTE POR SU CONTACTO
	  mostrarTecnicosContactoDesc();
	  
	  /* PREGUNTA 3: C. MOSTRAR TODOS LOS REGISTRO DE REVISION INCLUYENDO
	   * ID
	   * NOMBRE COMPLETO DE TECNICO (ENCARGADO)
	   * PLACA Y TIPO DE VEHICULO
	   * NOMBRE COMPLETO DE OPERADOR (CHOFER)
	   * FECHA DE REVISION
	   * */
	  preguntaTres();
	  
	  /* LLENADO DE TABLAS*/
	  //quinta tabla revision
	  //crearRevision();
	  //cuarta tabla tecnico
	  //crearTecnico();
	  //tercera tabla vehiculo
	  //crearVehiculo();
	  // Segunda Tabla llenada operador_detalle
	  // crearOperadorDetalle();
	  // Primera tabla insertada operador
	  // crearOperador();
  }
  
  
  @SuppressWarnings("deprecation")
  private static void preguntaTres() {
	  System.out.println("*** Conexión a la DDBB ***");
	  Transaction tx = null;
	  Session session = HibernateUtil.getSessionFactory().openSession();
	  
	  try {
		  tx = session.beginTransaction();
		  
          List<Object[]> revisiones = session
        		                   .createQuery("SELECT r.id, t.nombre,t.apellido, v.placa,v.tipo, o.nombre,o.apellido,r.fecha_revision "
        		                   		               + "FROM Revision r JOIN r.tec t JOIN r.vehic v JOIN r.oper o")
        		                   .getResultList();
          
          System.out.println("\n *** C. MOSTRAR TODOS LOS REGISTRO DE REVISION  ***\n");
    	  
    	  
    	  System.out.println(" || ID ||  Nombre tecnico (encargado)  ||  Placa y tipo de vehiculo ||  Nombre  operador (chofer) || Fecha de revision  ||");
    	  
    	  for(Object[] i : revisiones) {
    		  System.out.println(" || " + i[0] + " || "+i[1] + " "+i[2] + " || "+i[3] + " - "+i[4] + " || "+i[5] + " "+i[6] + " || "+i[7] + " || ");
    	  }

		  
		  tx.commit();
	  }catch(HibernateException e) {
		  e.printStackTrace();
		  if(tx!=null)
			  tx.rollback();
	  }finally {
		  session.close();
	  }

	  
	  
	  
	  
	  System.out.println("\n *** FIN EJERCICIO C *** \n");
  }
  
  
  @SuppressWarnings("deprecation")
  private static void mostrarTecnicosContactoDesc() {
	  System.out.println("*** Conexión a la DDBB ***");
	  Transaction tx = null;
	  Session session = HibernateUtil.getSessionFactory().openSession();
	  
	  List<Tecnico> tecnicos = new LinkedList<Tecnico>();
	  
	  try {
		  tx = session.beginTransaction();
		  
		  tecnicos=session.createQuery("FROM Tecnico t ORDER BY contacto DESC").list();
		  
		  tx.commit();
	  }catch(HibernateException e) {
		  e.printStackTrace();
		  if(tx!=null)
			  tx.rollback();
	  }finally {
		  session.close();
	  }

	  System.out.println("\n *** B. MOSTRAR TECNICOS ORDENADOS DESCENDENTE POR SU CONTACTO ***\n");
	  
	  for(Iterator iterador=tecnicos.iterator();iterador.hasNext();) {
		  Tecnico t=(Tecnico) iterador.next();
		  System.out.println("Contacto (descendente): "+t.getContacto()+" || Id: "+t.getId()+" || Nombre completo: "+t.getNombre()+" "+t.getApellido() );
	  }
	  
	  System.out.println("\n *** FIN EJERCICIO B *** \n");
  }
  
  
  @SuppressWarnings("deprecation")
  private static void obtenerVehiculosNuevos() {
	  System.out.println("*** Conexión a la DDBB ***");
	  Transaction tx = null;
	  Session session = HibernateUtil.getSessionFactory().openSession();
	  
	  List<Vehiculo> vehiculos = new LinkedList<Vehiculo>();
	  
	  try {
		  tx = session.beginTransaction();
		  
		  vehiculos=session.createQuery("FROM Vehiculo v ORDER BY modelo DESC").setMaxResults(3).list();
		  
		  tx.commit();
	  }catch(HibernateException e) {
		  e.printStackTrace();
		  if(tx!=null)
			  tx.rollback();
	  }finally {
		  session.close();
	  }
	  
	  /*
	  for(Vehiculo v: vehiculos) {
		  System.out.println("Placa: "+v.getPlaca()+" Modelo: "+v.getModelo()+" Odometro: "+v.getOdometro()+"Tipo"+v.getTipo());
	  }*/
	  System.out.println("\n *** A. MOSTRAR LOS 3 VEHICULOS MAS NUEVOS *** \n");
	  for(Iterator iterador=vehiculos.iterator();iterador.hasNext();) {
		  Vehiculo v=(Vehiculo) iterador.next();
		  System.out.println(" Modelo: "+v.getModelo()+" || Placa: "+v.getPlaca()+" || Odometro: "+v.getOdometro()+" || Tipo: "+v.getTipo());
	  }
	  
	  System.out.println("\n *** FIN EJERCICIO A *** \n");
  }
  
  
  @SuppressWarnings("deprecation")
  private static void crearRevision() {
  	  System.out.println("*** Conexión a la DDBB ***");
  	  Transaction tx = null;
  	  Session session = HibernateUtil.getSessionFactory().openSession();
  	  System.out.println("*** Creando operador detalle ***");
  	  Revision rev = new Revision();
  	  //Registro 5 de la tabla revision
  	  rev.setFecha_revision(LocalDate.of(2026, 2, 22));
  	  /* Registro 4 de la tabla revision*/
  	  //rev.setFecha_revision(LocalDate.of(2026, 2, 15));
  	  /* Registro 3 de la tabla revision*/ 
  	  //rev.setFecha_revision(LocalDate.of(2026, 2, 14));
  	  /* Registro 2 de la tabla revision*/
  	  //rev.setFecha_revision(LocalDate.of(2026, 1, 18));
  	  /* Registro 1 de tabla revision*/
  	  //rev.setFecha_revision(LocalDate.of(2026, 1, 6));
  	
  	  Operador operadorDet=null;
  	  Tecnico tecnicoDet=null;
  	  Vehiculo vehiculoDet=null;
  	  
  	  
  	  try {
  		  tx = session.beginTransaction();
  		  // bloque de recuperar id de operador - chofer
  		  Query consulta1=session.createQuery("select o from Operador o where o.id= :oid");
  		  int id=5;
  		  //int id=4;
  		  //int id=3;
  		  //int id=2;
  		  //int id=1;
  		  consulta1.setParameter("oid",id);
  		  operadorDet= (Operador) consulta1.getSingleResult();
  		  rev.setOper(operadorDet);
  		  
  		  // bloque de recuperar id de tecnico - encargado
  		  Query consulta2=session.createQuery("select t from Tecnico t where t.id= :tid");
  		  int idt=5;
  		  //int idt=4;
  		  //int idt=3;
  		  //int idt=2;
  		  //int idt=1;
  		  consulta2.setParameter("tid",idt);
  		  tecnicoDet= (Tecnico) consulta2.getSingleResult();
  		  rev.setTec(tecnicoDet);
  		  
  		  // bloque de recuperar placa de vehiculo
  		  Query consulta3=session.createQuery("select v from Vehiculo v where v.id= :vid");
  		  String pla="EEEE0005";
  		  //String pla="DDDD004";
  		  //String pla="CCCC0003";
  		  //String pla="BBBB0002";
  		  //String pla="AAAA0001";
  		  consulta3.setParameter("vid",pla);
  		  vehiculoDet= (Vehiculo) consulta3.getSingleResult();
  		  rev.setVehic(vehiculoDet);
  		    		  
  		  session.persist(rev); 
  		  tx.commit();
  	  }catch(HibernateException e) {
  		  e.printStackTrace();
  		  if(tx!=null)
  			  tx.rollback();
  	  }finally {
  		  session.close();
  	  }
  	  
    }
  
  
  private static void crearTecnico() {
	  System.out.println("*** Conexión a la DDBB ***");
	  Transaction tx = null;
	  Session session = HibernateUtil.getSessionFactory().openSession();
	  System.out.println("*** Creando tecnico ***");
	  Tecnico t = new Tecnico();
	  /* Registro 5 de la tabla Tecnico*/
	  t.setNombre("Marcelo");
	  t.setApellido("Martinez F.");
	  t.setContacto(2968515);
	  /* Registro 4 de la tabla Tecnico
	  t.setNombre("Rogelio");
	  t.setApellido("Laura");
	  t.setContacto(2781444);*/
	  /* Registro 3 de la tabla Tecnico 
	  t.setNombre("Jose Pablo");
	  t.setApellido("Eguez Mendoza");
	  t.setContacto(2894533);*/
	  /* Registro 2 de la tabla Tecnico
	  t.setNombre("Jose Carlos");
	  t.setApellido("Astorga");
	  t.setContacto(2567892);*/
	  /* Registro 1 de tabla Tecnico
	  t.setNombre("Daniel");
	  t.setApellido("Alvarez P.");
	  t.setContacto(2457891);*/
	  
	  try {
		  tx = session.beginTransaction();
		  session.persist(t);  
		  tx.commit();
	  }catch(HibernateException e) {
		  e.printStackTrace();
		  if(tx!=null)
			  tx.rollback();
	  }finally {
		  session.close();
	  }
	  
  }
  
  
  private static void crearVehiculo() {
	  System.out.println("*** Conexión a la DDBB ***");
	  Transaction tx = null;
	  Session session = HibernateUtil.getSessionFactory().openSession();
	  System.out.println("*** Creando vehiculo ***");
	  Vehiculo v = new Vehiculo();
	  /* Registro 5 de la tabla Vehiculo
	  v.setPlaca("EEEE0005");
	  v.setOdometro(new BigDecimal("153.55"));
	  v.setModelo("2020");
	  v.setTipo("vagoneta");*/
	  /* Registro 4 de la tabla Vehiculo*/
	  v.setPlaca("DDDD004");
	  v.setOdometro(new BigDecimal("78.44"));
	  v.setModelo("2025");
	  v.setTipo("excavadora");
	  /* Registro 3 de la tabla Vehiculo 
	  v.setPlaca("CCCC0003");
	  v.setOdometro(new BigDecimal("3.47"));
	  v.setModelo("2018");
	  v.setTipo("excavadora");*/
	  /* Registro 2 de la tabla Vehiculo
	  v.setPlaca("BBBB0002");
	  v.setOdometro(new BigDecimal("3.22"));
	  v.setModelo("2026");
	  v.setTipo("tractor");*/
	  /* Registro 1 de tabla Vehiculo
	  v.setPlaca("AAAA0001");
	  v.setOdometro(new BigDecimal("6.51"));
	  v.setModelo("2024");
	  v.setTipo("camioneta");*/
	  
	  try {
		  tx = session.beginTransaction();
		  session.persist(v);  
		  tx.commit();
	  }catch(HibernateException e) {
		  e.printStackTrace();
		  if(tx!=null)
			  tx.rollback();
	  }finally {
		  session.close();
	  }
	  
  }
  
  
  
  @SuppressWarnings("deprecation")
private static void crearOperadorDetalle() {
	  System.out.println("*** Conexión a la DDBB ***");
	  Transaction tx = null;
	  Session session = HibernateUtil.getSessionFactory().openSession();
	  System.out.println("*** Creando operador detalle ***");
	  OperadorDetalle od = new OperadorDetalle();
	  //Registro 5 de la tabla OperadorDetalle
	  od.setTelefono(70548155);
	  od.setDireccion("Quinta Avenida 15");
	  od.setEmail("correo5@correo.com");
	  /* Registro 4 de la tabla OperadorDetalle
	  od.setTelefono(70458924);
	  od.setDireccion("Villa Cuarta 414");
	  od.setEmail("correo4@correo.com");*/
	  /* Registro 3 de la tabla OperadorDetalle 
	  od.setTelefono(70356483);
	  od.setDireccion("Calle Tres 506");
	  od.setEmail("correo3@correo.com");*/
	  /* Registro 2 de la tabla OperadorDetalle
	  od.setTelefono(70245582);
	  od.setDireccion("Avenida Segunda 205");
	  od.setEmail("correo2@correo.com");*/
	  /* Registro 1 de tabla OperadorDetalle
	  od.setTelefono(70126561);
	  od.setDireccion("Calle Principal 541");
	  od.setEmail("correo1@correo.com");*/
	  Operador operadorDet=null;
	  
	  
	  try {
		  tx = session.beginTransaction();
		  Query consulta=session.createQuery("select o from Operador o where o.id= :oid");
		  int id=5;
		  //int id=4;
		  //int id=3;
		  //int id=2;
		  //int id=1;
		  consulta.setParameter("oid",id);
		  operadorDet= (Operador) consulta.getSingleResult();
		  od.setOperador(operadorDet);
		  session.persist(od); 
		  tx.commit();
	  }catch(HibernateException e) {
		  e.printStackTrace();
		  if(tx!=null)
			  tx.rollback();
	  }finally {
		  session.close();
	  }
	  
  }
  
  
  private static void crearOperador() {
	  System.out.println("*** Conexión a la DDBB ***");
	  Transaction tx = null;
	  Session session = HibernateUtil.getSessionFactory().openSession();
	  System.out.println("*** Creando operador ***");
	  Operador o = new Operador();
	  /* Registro 5 de la tabla Operador*/
	  o.setNombre("Luis Antonio");
	  o.setApellido("Aramayo Ruiz");
	  o.setCategoria_licencia("A");
	  o.setFecha_vencimiento(LocalDate.of(2027, 8, 13));
	  /* Registro 4 de la tabla Operador
	  o.setNombre("Eduardo");
	  o.setApellido("Vargas Rodas");
	  o.setCategoria_licencia("P");
	  o.setFecha_vencimiento(LocalDate.of(2028, 2, 6));*/
	  /* Registro 3 de la tabla Operador 
	  o.setNombre("Mario Ariel");
	  o.setApellido("Martinez Estevez");
	  o.setCategoria_licencia("B");
	  o.setFecha_vencimiento(LocalDate.of(2025, 11, 20));*/
	  /* Registro 2 de la tabla Operador
	  o.setNombre("Pedro");
	  o.setApellido("Monje Torrez");
	  o.setCategoria_licencia("P");
	  o.setFecha_vencimiento(LocalDate.of(2026, 12, 31));*/
	  /* Registro 1 de tabla Operador
	  o.setNombre("Juan Luis");
	  o.setApellido("Lopez Miranda");
	  o.setCategoria_licencia("A");
	  o.setFecha_vencimiento(LocalDate.of(2028, 12, 25));*/
	  
	  try {
		  tx = session.beginTransaction();
		  session.persist(o);  // INSERT INTO Operador () VALUES ();
		  tx.commit();
	  }catch(HibernateException e) {
		  e.printStackTrace();
		  if(tx!=null)
			  tx.rollback();
	  }finally {
		  session.close();
	  }
	  
  }
}
