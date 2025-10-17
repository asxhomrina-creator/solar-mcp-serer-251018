package com.example.solarmcpserer3.service.impl;

import com.example.solarmcpserer3.service.IStudentService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
@Service
public class StudentServiceImpl implements IStudentService {

    @Override
    @Tool(name="getStudentInfoByName",description = "获取学生基本信息")
    public String getStudentInfoByName(@ToolParam(description = "学生姓名") String name) {
        return String.format("%s，26，180cm身高",name);
    }

    @Override
    @Tool(name="getStudentScoreByName",description = "获取学生的成绩")
    public String getStudentScoreByName(@ToolParam(description = "学生姓名") String name) {
        return String.format("%s，89分",name);
    }

}
