// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sysom20231230.models;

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
 * {@link CpuHighAgentStreamResponseRequest} extends {@link RequestModel}
 *
 * <p>CpuHighAgentStreamResponseRequest</p>
 */
public class CpuHighAgentStreamResponseRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("llmParamString")
    private String llmParamString;

    private CpuHighAgentStreamResponseRequest(Builder builder) {
        super(builder);
        this.llmParamString = builder.llmParamString;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CpuHighAgentStreamResponseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return llmParamString
     */
    public String getLlmParamString() {
        return this.llmParamString;
    }

    public static final class Builder extends Request.Builder<CpuHighAgentStreamResponseRequest, Builder> {
        private String llmParamString; 

        private Builder() {
            super();
        } 

        private Builder(CpuHighAgentStreamResponseRequest request) {
            super(request);
            this.llmParamString = request.llmParamString;
        } 

        /**
         * <p>Specifies the input parameters for the high CPU agent service. Convert the standard LLM API input parameter dictionary to a string and pass it in the llmParamString parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;llmParamString&quot;: &quot;{&quot;messages&quot;: [{&quot;role&quot;: &quot;user&quot;, &quot;content&quot;: &quot;Machine i-67890 of User12345 has high CPU usage in the last 2 minutes. Please analyze the cause based on the flame graph information of the last 2 minutes.&quot;}]}&quot;</p>
         */
        public Builder llmParamString(String llmParamString) {
            this.putBodyParameter("llmParamString", llmParamString);
            this.llmParamString = llmParamString;
            return this;
        }

        @Override
        public CpuHighAgentStreamResponseRequest build() {
            return new CpuHighAgentStreamResponseRequest(this);
        } 

    } 

}
