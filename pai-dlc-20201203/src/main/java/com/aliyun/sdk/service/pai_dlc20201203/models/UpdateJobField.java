// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link UpdateJobField} extends {@link TeaModel}
 *
 * <p>UpdateJobField</p>
 */
public class UpdateJobField extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExpectedValue")
    private String expectedValue;

    @com.aliyun.core.annotation.NameInMap("Field")
    private String field;

    @com.aliyun.core.annotation.NameInMap("OperationID")
    private String operationID;

    @com.aliyun.core.annotation.NameInMap("ReasonCode")
    private String reasonCode;

    @com.aliyun.core.annotation.NameInMap("ReasonMessage")
    private String reasonMessage;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private UpdateJobField(Builder builder) {
        this.expectedValue = builder.expectedValue;
        this.field = builder.field;
        this.operationID = builder.operationID;
        this.reasonCode = builder.reasonCode;
        this.reasonMessage = builder.reasonMessage;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateJobField create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expectedValue
     */
    public String getExpectedValue() {
        return this.expectedValue;
    }

    /**
     * @return field
     */
    public String getField() {
        return this.field;
    }

    /**
     * @return operationID
     */
    public String getOperationID() {
        return this.operationID;
    }

    /**
     * @return reasonCode
     */
    public String getReasonCode() {
        return this.reasonCode;
    }

    /**
     * @return reasonMessage
     */
    public String getReasonMessage() {
        return this.reasonMessage;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String expectedValue; 
        private String field; 
        private String operationID; 
        private String reasonCode; 
        private String reasonMessage; 
        private String status; 

        private Builder() {
        } 

        private Builder(UpdateJobField model) {
            this.expectedValue = model.expectedValue;
            this.field = model.field;
            this.operationID = model.operationID;
            this.reasonCode = model.reasonCode;
            this.reasonMessage = model.reasonMessage;
            this.status = model.status;
        } 

        /**
         * <p>The expected value of the UpdateJob asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;dlcxxx-master-0&quot;]</p>
         */
        public Builder expectedValue(String expectedValue) {
            this.expectedValue = expectedValue;
            return this;
        }

        /**
         * <p>The field of the UpdateJob asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>HotReplace</p>
         */
        public Builder field(String field) {
            this.field = field;
            return this;
        }

        /**
         * <p>The ID of the UpdateJob asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>oper14xxx</p>
         */
        public Builder operationID(String operationID) {
            this.operationID = operationID;
            return this;
        }

        /**
         * <p>The error code of the UpdateJob asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Completed</p>
         */
        public Builder reasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }

        /**
         * <p>The error message of the UpdateJob asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder reasonMessage(String reasonMessage) {
            this.reasonMessage = reasonMessage;
            return this;
        }

        /**
         * <p>The status of the UpdateJob asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Succeeded</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public UpdateJobField build() {
            return new UpdateJobField(this);
        } 

    } 

}
