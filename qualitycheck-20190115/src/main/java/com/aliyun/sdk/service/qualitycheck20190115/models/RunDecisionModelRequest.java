// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qualitycheck20190115.models;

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
 * {@link RunDecisionModelRequest} extends {@link RequestModel}
 *
 * <p>RunDecisionModelRequest</p>
 */
public class RunDecisionModelRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Input")
    @com.aliyun.core.annotation.Validation(required = true)
    private Object input;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ModelCode")
    private String modelCode;

    private RunDecisionModelRequest(Builder builder) {
        super(builder);
        this.input = builder.input;
        this.modelCode = builder.modelCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunDecisionModelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return input
     */
    public Object getInput() {
        return this.input;
    }

    /**
     * @return modelCode
     */
    public String getModelCode() {
        return this.modelCode;
    }

    public static final class Builder extends Request.Builder<RunDecisionModelRequest, Builder> {
        private Object input; 
        private String modelCode; 

        private Builder() {
            super();
        } 

        private Builder(RunDecisionModelRequest request) {
            super(request);
            this.input = request.input;
            this.modelCode = request.modelCode;
        } 

        /**
         * <p>The model input. Specify a JSON object that contains the shared context <code>state</code> and the question set <code>questions</code>. You can submit 1 to 16 questions at a time. The example in the table only determines the refund status. For the combined usage of the three question types, refer to the supplementary description of request parameters below.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;state&quot;:&quot;Agent: I have processed your refund, and the funds have been credited to your account.&quot;,&quot;questions&quot;:{&quot;refund&quot;:{&quot;type&quot;:&quot;choice&quot;,&quot;instructions&quot;:&quot;Has the agent completed the refund?&quot;,&quot;criteria&quot;:{&quot;Refunded&quot;:&quot;The refund has been credited to the account.&quot;,&quot;Not refunded&quot;:&quot;The refund has not been completed.&quot;}}}}</p>
         */
        public Builder input(Object input) {
            String inputShrink = shrink(input, "Input", "json");
            this.putBodyParameter("Input", inputShrink);
            this.input = input;
            return this;
        }

        /**
         * <p>The decision model specification. Explicitly specify <code>JEV_PLUS</code> or <code>JEV_TURBO</code> in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>JEV_PLUS</p>
         */
        public Builder modelCode(String modelCode) {
            this.putBodyParameter("ModelCode", modelCode);
            this.modelCode = modelCode;
            return this;
        }

        @Override
        public RunDecisionModelRequest build() {
            return new RunDecisionModelRequest(this);
        } 

    } 

}
