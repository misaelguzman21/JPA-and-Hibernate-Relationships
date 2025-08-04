package com.misael.curso.springboot.jpa.springboot_jpa_relationships;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.misael.curso.springboot.jpa.springboot_jpa_relationships.entities.Address;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.entities.Client;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.entities.ClientDetails;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.entities.Course;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.entities.Invoice;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.entities.Student;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.repositories.ClientDetailsRepository;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.repositories.ClientRepository;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.repositories.CourseRepository;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.repositories.InvoiceRepository;
import com.misael.curso.springboot.jpa.springboot_jpa_relationships.repositories.StudentRepository;

@SpringBootApplication
public class SpringbootJpaRelationshipsApplication implements CommandLineRunner {

	@Autowired
	private ClientRepository clientRepository;

	@Autowired
	private InvoiceRepository invoiceRepository;

	@Autowired
	private ClientDetailsRepository clientDetailsRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private CourseRepository courseRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootJpaRelationshipsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		removeManyToManyFindBidireccional();
	}

	@Transactional
	public void removeManyToManyFindBidireccional(){
		Optional<Student> optionalStudent1 = studentRepository.findOneWithCourses(1L);
		Optional<Student> optionalStudent2 = studentRepository.findOneWithCourses(2L);

		Student student1 = optionalStudent1.get();
		Student student2 = optionalStudent2.get();

		Course course1 = courseRepository.findOneWithStudents(1L).get();
		Course course2 = courseRepository.findOneWithStudents(2L).get();

		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);

		Optional<Student> optionalStudentDB = studentRepository.findOneWithCourses(1L);
		if(optionalStudentDB.isPresent()){
			Student studentDB = optionalStudentDB.orElseThrow();
			Optional<Course> optionalCourseDB = courseRepository.findOneWithStudents(1L);
			if(optionalCourseDB.isPresent()){
				Course courseDB = optionalCourseDB.orElseThrow();
				studentDB.removeCourse(courseDB);

				studentRepository.save(studentDB);
				System.out.println("Información de estudiante después de eliminar el curso: ");
				System.out.println(studentDB);
			}
		}
	}

	@Transactional
	public void manyToManyFindBidireccional(){
		Optional<Student> optionalStudent1 = studentRepository.findOneWithCourses(1L);
		Optional<Student> optionalStudent2 = studentRepository.findOneWithCourses(2L);

		Student student1 = optionalStudent1.get();
		Student student2 = optionalStudent2.get();

		Course course1 = courseRepository.findOneWithStudents(1L).get();
		Course course2 = courseRepository.findOneWithStudents(2L).get();

		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);
	}

	@Transactional
	public void removeManyToManyBidireccional(){
		Student student1 = new Student("Misael", "Guzmán");
		Student student2 = new Student("Roberto", "Gutiérrez");

		Course course1 = new Course("Curso Master de Java", "Andrés");
		Course course2 = new Course("AWS Certified Cloud Practitioner Course", "Billie Eillish");

		//student1.setCourses(Set.of(course1, course2));
		//student2.setCourses(Set.of(course2));
		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);
		
		Optional<Student> optionalStudentDB = studentRepository.findOneWithCourses(3L);
		if(optionalStudentDB.isPresent()){
			Student studentDB = optionalStudentDB.orElseThrow();
			Optional<Course> optionalCourseDB = courseRepository.findOneWithStudents(3L);
			if(optionalCourseDB.isPresent()){
				Course courseDB = optionalCourseDB.orElseThrow();
				studentDB.removeCourse(courseDB);

				studentRepository.save(studentDB);
				System.out.println("Información de estudiante después de eliminar el curso: ");
				System.out.println(studentDB);
			}
		}
	}

	@Transactional
	public void manyToManyBidireccional(){
		Student student1 = new Student("Misael", "Guzmán");
		Student student2 = new Student("Roberto", "Gutiérrez");

		Course course1 = new Course("Curso Master de Java", "Andrés");
		Course course2 = new Course("AWS Certified Cloud Practitioner Course", "Billie Eillish");

		//student1.setCourses(Set.of(course1, course2));
		//student2.setCourses(Set.of(course2));
		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);
	}

	@Transactional
	public void manyToManyRemove(){
		Student student1 = new Student("Misael", "Guzmán");
		Student student2 = new Student("Roberto", "Gutiérrez");

		Course course1 = new Course("Curso Master de Java", "Andrés");
		Course course2 = new Course("AWS Certified Cloud Practitioner Course", "Billie Eillish");

		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);

		Optional<Student> optionalStudentDB = studentRepository.findOneWithCourses(3L);
		if(optionalStudentDB.isPresent()){
			Student studentDB = optionalStudentDB.orElseThrow();
			Optional<Course> optionalCourseDB = courseRepository.findById(3L);
			if(optionalCourseDB.isPresent()){
				Course courseDB = optionalCourseDB.orElseThrow();
				studentDB.getCourses().remove(courseDB);

				studentRepository.save(studentDB);
				System.out.println("Información de estudiante después de eliminar el curso: ");
				System.out.println(studentDB);
			}
		}

	}

	@Transactional
	public void manyToManyRemoveFind(){
		Optional<Student> optionalStudent1 = studentRepository.findById(1L);
		Optional<Student> optionalStudent2 = studentRepository.findById(2L);

		Student student1 = optionalStudent1.get();
		Student student2 = optionalStudent2.get();

		Course course1 = courseRepository.findById(1L).get();
		Course course2 = courseRepository.findById(2L).get();

		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);

		Optional<Student> optionalStudentDB = studentRepository.findOneWithCourses(1L);
		if(optionalStudentDB.isPresent()){
			Student studentDB = optionalStudentDB.orElseThrow();
			Optional<Course> optionalCourseDB = courseRepository.findById(2L);
			if(optionalCourseDB.isPresent()){
				Course courseDB = optionalCourseDB.orElseThrow();
				studentDB.getCourses().remove(courseDB);

				studentRepository.save(studentDB);
				System.out.println("Información de estudiante después de eliminar el curso: ");
				System.out.println(studentDB);
			}
		}
	}

	@Transactional
	public void manyToManyFind(){
		Optional<Student> optionalStudent1 = studentRepository.findById(1L);
		Optional<Student> optionalStudent2 = studentRepository.findById(2L);

		Student student1 = optionalStudent1.get();
		Student student2 = optionalStudent2.get();

		Course course1 = courseRepository.findById(1L).get();
		Course course2 = courseRepository.findById(2L).get();

		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);
	}

	@Transactional
	public void manyToMany(){
		Student student1 = new Student("Misael", "Guzmán");
		Student student2 = new Student("Roberto", "Gutiérrez");

		Course course1 = new Course("Curso Master de Java", "Andrés");
		Course course2 = new Course("AWS Certified Cloud Practitioner Course", "Billie Eillish");

		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(Arrays.asList(student1, student2));
		System.out.println(student1);
		System.out.println(student2);

	}

	@Transactional
	public void oneToOneBidireccionalFindById(){
		Optional<Client> optionalClient = clientRepository.findOne(3L);
		optionalClient.ifPresent(client -> {
			ClientDetails clientDetails = new ClientDetails(true, 5000);

			client.setClientDetails(clientDetails);
			clientRepository.save(client);


			System.out.println(client);
		});
	}

	@Transactional
	public void oneToOneBidireccional(){
		Client client = new Client("Ever", "Zavala");

		ClientDetails clientDetails = new ClientDetails(true, 5000);

		client.setClientDetails(clientDetails);
		clientRepository.save(client);

		System.out.println(client);
	}

	@Transactional
	public void oneToOneFindById(){
		ClientDetails clientDetails = new ClientDetails(true, 5000);
		clientDetailsRepository.save(clientDetails);

		Optional<Client> optionalClient = clientRepository.findOne(2L); 
		optionalClient.ifPresent(client -> {
			client.setClientDetails(clientDetails);
			clientRepository.save(client);

			System.out.println(client);
		});
	}


	@Transactional
	public void oneToOne(){
		ClientDetails clientDetails = new ClientDetails(true, 5000);
		clientDetailsRepository.save(clientDetails);

		Client client = new Client("Ever", "Zavala");
		client.setClientDetails(clientDetails);
		clientRepository.save(client);

		System.out.println(client);
	}

	@Transactional
	public void removeInvoiceBidireccional(){
		Client client = new Client("Gilberto", "Mora");


		Invoice invoice1 = new Invoice("compras de la casa", 5000L);
		Invoice invoice2 = new Invoice("compras de oficina", 8000L);

		client.addInvoice(invoice1).addInvoice(invoice2);

		clientRepository.save(client);
		System.out.println(client);

		Optional<Client> optionalClientDB = clientRepository.findOne(3L);
		optionalClientDB.ifPresent(clientDB -> {
			Invoice invoice3 = new Invoice("compras de la casa", 5000L);
			invoice3.setId(1L);
			Optional<Invoice> optionalInvoice = Optional.of(invoice3); //invoiceRepository.findById(2L)
			optionalInvoice.ifPresent(invoice -> {
				clientDB.removeInvoice(invoice);

				clientRepository.save(clientDB);
				System.out.println(clientDB);
			});
		});
	}

	@Transactional
	public void removeInvoiceBidireccionalById(){
		Optional<Client> optionalClient = clientRepository.findOne(1L);

		optionalClient.ifPresent(client -> {
			Invoice invoice1 = new Invoice("compras de la casa", 5000L);
			Invoice invoice2 = new Invoice("compras de oficina", 8000L);

			client.addInvoice(invoice1).addInvoice(invoice2);

			clientRepository.save(client);
			System.out.println(client);
		});

		Optional<Client> optionalClientDB = clientRepository.findOne(1L);
		optionalClientDB.ifPresent(client -> {
			Invoice invoice3 = new Invoice("compras de la casa", 5000L);
			invoice3.setId(1L);
			Optional<Invoice> optionalInvoice = Optional.of(invoice3); //invoiceRepository.findById(2L)
			optionalInvoice.ifPresent(invoice -> {
				client.removeInvoice(invoice);

				clientRepository.save(client);
				System.out.println(client);
			});
		});
	}

	@Transactional
	public void oneToManyInvoiceBidireccionalFindById(){
		Optional<Client> optionalClient = clientRepository.findOne(1L);
		optionalClient.ifPresent(client -> {
			Invoice invoice1 = new Invoice("compras de la casa", 5000L);
			Invoice invoice2 = new Invoice("compras de oficina", 8000L);

			client.addInvoice(invoice1).addInvoice(invoice2);

			clientRepository.save(client);
			System.out.println(client);
		});
	}


	@Transactional
	public void oneToManyInvoiceBidireccional(){
		Client client = new Client("Gilberto", "Mora");

		Invoice invoice1 = new Invoice("compras de la casa", 5000L);
		Invoice invoice2 = new Invoice("compras de oficina", 8000L);

		client.addInvoice(invoice1).addInvoice(invoice2);

		clientRepository.save(client);
		System.out.println(client);
	}


	@Transactional
	public void removeAddressFindById(){
		Optional<Client> optionalClient = clientRepository.findById(1L);
		optionalClient.ifPresent(client->{
			Address address1 = new Address("Centenario", 286);
			Address address2 = new Address("Privada Camino Real", 114);

			Set<Address> addressSet = new HashSet<>();
			addressSet.add(address1);
			addressSet.add(address2);
			client.setAddresses(addressSet);

			clientRepository.save(client);
			System.out.println(client);

			Optional<Client> optionalClient2 = clientRepository.findOneWithAddresses(1L);
			optionalClient2.ifPresent(c -> {
				c.getAddresses().remove(address2);
				clientRepository.save(c);
				System.out.println(c);
			});
		});
	}

	@Transactional
	public void removeAddress(){
		Client client = new Client("Gilberto", "Mora");
		Address address1 = new Address("Centenario", 286);
		Address address2 = new Address("Privada Camino Real", 114);

		client.getAddresses().add(address1);
		client.getAddresses().add(address2);

		clientRepository.save(client);
		System.out.println(client);

		Optional<Client> optionalClient = clientRepository.findById(3L);
		optionalClient.ifPresent(c -> {
			c.getAddresses().remove(address1);
			clientRepository.save(c);
			System.out.println(c);
		});
	}

	@Transactional
	public void oneToManyFindById(){
		Optional<Client> optionalClient = clientRepository.findById(1L);
		optionalClient.ifPresent(client->{
			Address address1 = new Address("Centenario", 286);
			Address address2 = new Address("Privada Camino Real", 114);

			Set<Address> addressSet = new HashSet<>();
			addressSet.add(address1);
			addressSet.add(address2);
			client.setAddresses(addressSet);

			clientRepository.save(client);
			System.out.println(client);
		});
	}

	@Transactional
	public void oneToMany(){
		Client client = new Client("Gilberto", "Mora");
		Address address1 = new Address("Centenario", 286);
		Address address2 = new Address("Privada Camino Real", 114);

		client.getAddresses().add(address1);
		client.getAddresses().add(address2);

		clientRepository.save(client);
		System.out.println(client);
	}

	@Transactional
	public void manyToOne(){
		Client client = new Client("John", "Doe");
		clientRepository.save(client);

		Invoice invoice = new Invoice("Compras de oficina", 2000L);
		invoice.setClient(client);
		Invoice invoiceDB = invoiceRepository.save(invoice);
		System.out.println(invoiceDB);
	}

	@Transactional
	public void manyToOneFindByIdClient(){
		Optional<Client> optionalClient = clientRepository.findById(1L);
		if(optionalClient.isPresent()){
			Client client = optionalClient.orElseThrow();
			Invoice invoice = new Invoice("Compras de oficina", 2000L);
			invoice.setClient(client);
			Invoice invoiceDB = invoiceRepository.save(invoice);
			System.out.println(invoiceDB);
		}
	}
}


