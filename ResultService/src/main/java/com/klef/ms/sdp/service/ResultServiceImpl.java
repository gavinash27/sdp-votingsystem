package com.klef.ms.sdp.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.ResultRequest;
import com.klef.ms.sdp.dto.ResultResponse;
import com.klef.ms.sdp.entity.Result;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.exception.ResultAlreadyExistsException;
import com.klef.ms.sdp.repository.ResultRepository;

@Service
public class ResultServiceImpl implements ResultService
{
    @Autowired
    private ResultRepository resultRepository;

    @Override
    public ResultResponse addResult(ResultRequest resultRequest)
    {
        boolean resultExists = resultRepository.existsByElectionIdAndCandidateId(
                resultRequest.getElectionId(),
                resultRequest.getCandidateId());

        if(resultExists)
        {
            throw new ResultAlreadyExistsException(
                    "Result already exists for this election and candidate");
        }

        Result result = new Result();

        BeanUtils.copyProperties(resultRequest, result);

        Result savedResult = resultRepository.save(result);

        ResultResponse response = new ResultResponse();

        BeanUtils.copyProperties(savedResult, response);

        response.setMessage("Result added successfully");

        return response;
    }

    @Override
    public ResultResponse getResultById(Long resultId)
    {
        Result result = resultRepository.findById(resultId)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Result not found with id: " + resultId));

        ResultResponse response = new ResultResponse();

        BeanUtils.copyProperties(result, response);

        return response;
    }
}