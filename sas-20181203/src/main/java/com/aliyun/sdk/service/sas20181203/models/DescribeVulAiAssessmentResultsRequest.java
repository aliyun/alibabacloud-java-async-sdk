// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeVulAiAssessmentResultsRequest} extends {@link RequestModel}
 *
 * <p>DescribeVulAiAssessmentResultsRequest</p>
 */
public class DescribeVulAiAssessmentResultsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleNameList")
    private java.util.List<String> ruleNameList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TypeList")
    private java.util.List<String> typeList;

    private DescribeVulAiAssessmentResultsRequest(Builder builder) {
        super(builder);
        this.ruleNameList = builder.ruleNameList;
        this.typeList = builder.typeList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeVulAiAssessmentResultsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ruleNameList
     */
    public java.util.List<String> getRuleNameList() {
        return this.ruleNameList;
    }

    /**
     * @return typeList
     */
    public java.util.List<String> getTypeList() {
        return this.typeList;
    }

    public static final class Builder extends Request.Builder<DescribeVulAiAssessmentResultsRequest, Builder> {
        private java.util.List<String> ruleNameList; 
        private java.util.List<String> typeList; 

        private Builder() {
            super();
        } 

        private Builder(DescribeVulAiAssessmentResultsRequest request) {
            super(request);
            this.ruleNameList = request.ruleNameList;
            this.typeList = request.typeList;
        } 

        /**
         * <p>The list of vulnerability names.</p>
         */
        public Builder ruleNameList(java.util.List<String> ruleNameList) {
            this.putQueryParameter("RuleNameList", ruleNameList);
            this.ruleNameList = ruleNameList;
            return this;
        }

        /**
         * <p>The list of vulnerability types.</p>
         */
        public Builder typeList(java.util.List<String> typeList) {
            this.putQueryParameter("TypeList", typeList);
            this.typeList = typeList;
            return this;
        }

        @Override
        public DescribeVulAiAssessmentResultsRequest build() {
            return new DescribeVulAiAssessmentResultsRequest(this);
        } 

    } 

}
