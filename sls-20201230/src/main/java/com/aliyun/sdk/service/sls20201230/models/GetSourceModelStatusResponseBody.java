// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link GetSourceModelStatusResponseBody} extends {@link TeaModel}
 *
 * <p>GetSourceModelStatusResponseBody</p>
 */
public class GetSourceModelStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("elementCount")
    private Integer elementCount;

    @com.aliyun.core.annotation.NameInMap("taskState")
    private String taskState;

    private GetSourceModelStatusResponseBody(Builder builder) {
        this.elementCount = builder.elementCount;
        this.taskState = builder.taskState;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSourceModelStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return elementCount
     */
    public Integer getElementCount() {
        return this.elementCount;
    }

    /**
     * @return taskState
     */
    public String getTaskState() {
        return this.taskState;
    }

    public static final class Builder {
        private Integer elementCount; 
        private String taskState; 

        private Builder() {
        } 

        private Builder(GetSourceModelStatusResponseBody model) {
            this.elementCount = model.elementCount;
            this.taskState = model.taskState;
        } 

        /**
         * <p>The number of elements in the current model. The value is less than the final value while modeling is in progress and may be 0 when the task is initially submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        public Builder elementCount(Integer elementCount) {
            this.elementCount = elementCount;
            return this;
        }

        /**
         * <p>The status of the most recent modeling task. Valid values: pending (Queued), running (Generating), succeeded (Completed), failed (Failed), and none (No corresponding task exists and the model has no data).</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        public Builder taskState(String taskState) {
            this.taskState = taskState;
            return this;
        }

        public GetSourceModelStatusResponseBody build() {
            return new GetSourceModelStatusResponseBody(this);
        } 

    } 

}
