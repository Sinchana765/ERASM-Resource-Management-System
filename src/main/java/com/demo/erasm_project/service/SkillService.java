package com.demo.erasm_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Skill;
import com.demo.erasm_project.repository.SkillRepository;

@Service
public class SkillService {

	@Autowired
	private SkillRepository skillRepository;

	public Skill addSkill(Skill skill) {
		return skillRepository.save(skill);
	}

	public List<Skill> getAllSkills() {
		return skillRepository.findAll();
	}

	public Skill getSkill(int id) {
		Skill existingSkill =
				skillRepository.findById(id).orElse(null);

		if (existingSkill == null) {
			throw new RuntimeException(
					"Skill with given id does not exist");
		}

		return existingSkill;
	}

	public Skill modifySkill(int id, Skill newSkill) {
		Skill existingSkill =
				skillRepository.findById(id).orElse(null);

		if (existingSkill == null) {
			throw new RuntimeException("Unable to find skill");
		}

		existingSkill.setSkillName(newSkill.getSkillName());
		existingSkill.setCategory(newSkill.getCategory());
		existingSkill.setDescription(newSkill.getDescription());

		return skillRepository.save(existingSkill);
	}

	public String removeSkill(int id) {
		Skill existingSkill =
				skillRepository.findById(id).orElse(null);

		if (existingSkill == null) {
			throw new RuntimeException(
					"Unable to delete skill because skill does not exist");
		}

		skillRepository.deleteById(id);

		return "Skill removed successfully";
	}
}