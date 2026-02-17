package com.courseenrollemntsystem.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.courseenrollemntsystem.dao.InstructorDao;
import com.courseenrollemntsystem.dto.ResponseStructure;
import com.courseenrollemntsystem.entity.Course;
import com.courseenrollemntsystem.entity.Instructor;
import com.courseenrollemntsystem.entity.Student;
import com.courseenrollemntsystem.exception.IdNotFoundException;
import com.courseenrollemntsystem.exception.InstructorIdNotFoundException;


@Service
public class InstructorService {
	
	@Autowired
	private InstructorDao instructordao;

	//Adding Instructor
	public ResponseEntity<ResponseStructure<Instructor>> addInstructor(Instructor instructor) {
		Instructor addinstructor= instructordao.addInstructor(instructor);
		 ResponseStructure<Instructor> s= new ResponseStructure<Instructor>();
		 s.setStatusCode(HttpStatus.CREATED.value());
		 s.setMessage("Instructor Added Successfully");
		 s.setData(addinstructor);
		 return new ResponseEntity<ResponseStructure<Instructor>>(s,HttpStatus.CREATED);
	}
	
	//Get All Instructor
	public ResponseEntity<ResponseStructure<List<Instructor>>> getAllInstructor() {
		
		List<Instructor> instructor = instructordao.findAll();
	    ResponseStructure<List<Instructor>> structure = new ResponseStructure<>();
	    structure.setStatusCode(HttpStatus.OK.value());
	    structure.setMessage("All Instructor fetched successfully");
	    structure.setData(instructor);
	    return new ResponseEntity<ResponseStructure<List<Instructor>>>(structure, HttpStatus.OK);
	}

	//Get Instructor By Id
	public ResponseEntity<ResponseStructure<Instructor>> getInstructorById(int id) {
		Optional<Instructor> opt = instructordao.findById(id);
		 ResponseStructure<Instructor> res = new ResponseStructure<>();
	    if (opt.isPresent()) {
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Instructor found");
	        res.setData(opt.get());
	        return new ResponseEntity<ResponseStructure<Instructor>>(res,HttpStatus.OK);
	    } else {
	       throw new InstructorIdNotFoundException();
	    }
	}

	//Update Instructor
	public ResponseEntity<ResponseStructure<Instructor>> updateInstructor(Instructor instructor) {
		ResponseStructure<Instructor> s= new ResponseStructure<Instructor>();
		Optional<Instructor> optInstructor=instructordao.findById(instructor.getId());
		if(optInstructor.isPresent()) {
			Instructor updatedinstructor= instructordao.updateInstructor(instructor);
			 s.setStatusCode(HttpStatus.OK.value());
			 s.setMessage("Updated");
			 s.setData(updatedinstructor);
			 return new ResponseEntity<ResponseStructure<Instructor>>(s,HttpStatus.OK);
		}
		else {
			throw new InstructorIdNotFoundException();
		}
	}

	//Delete Instructor
	public ResponseEntity<ResponseStructure<String>> deleteInstructor(int id) {
		Optional<Instructor> opt = instructordao.findById(id);
		 ResponseStructure<String> response = new ResponseStructure<>();
		 if (opt.isPresent()) {
			 Instructor exist = opt.get();
			 instructordao.deleteById(id);  
		 	 response.setStatusCode(HttpStatus.OK.value());
		 	 response.setMessage("Success");
		 	 response.setData("Record deleted");  
		 	 return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		 } 
		 else {
			 throw new InstructorIdNotFoundException();
		 	}
	}

	//Get Student By Instructor Id
	public ResponseEntity<ResponseStructure<List<Student>>> getStudentByInstructorId(int instructorId) {
		ResponseStructure<List<Student>> structure = new ResponseStructure<>();
		Optional<Instructor> optInstructor = instructordao.findById(instructorId);
		if (optInstructor.isPresent()) {
			List<Student> student = instructordao.getStudentByInstructorId(instructorId);
			if (student.isEmpty()) {
				structure.setStatusCode(HttpStatus.NOT_FOUND.value());
				structure.setMessage("No students enrolled under Instructor ID");
				return new ResponseEntity<ResponseStructure<List<Student>>>(structure, HttpStatus.NOT_FOUND);
			}
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Students fetched successfully");
			structure.setData(student);
			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new InstructorIdNotFoundException();
		}
	}

}
