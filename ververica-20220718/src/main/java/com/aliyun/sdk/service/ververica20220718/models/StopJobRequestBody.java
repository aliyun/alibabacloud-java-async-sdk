// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link StopJobRequestBody} extends {@link TeaModel}
 *
 * <p>StopJobRequestBody</p>
 */
public class StopJobRequestBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("stopStrategy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String stopStrategy;

    private StopJobRequestBody(Builder builder) {
        this.stopStrategy = builder.stopStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StopJobRequestBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return stopStrategy
     */
    public String getStopStrategy() {
        return this.stopStrategy;
    }

    public static final class Builder {
        private String stopStrategy; 

        private Builder() {
        } 

        private Builder(StopJobRequestBody model) {
            this.stopStrategy = model.stopStrategy;
        } 

        /**
         * <p>The strategy that is used to stop a job. Valid values:</p>
         * <ul>
         * <li><code>NONE</code>: Directly stop the job.</li>
         * <li><code>STOP_WITH_SAVEPOINT</code>: Stop the job after a savepoint is generated.</li>
         * <li><code>STOP_WITH_DRAIN</code>: Stop the job and drain the pipeline. Use this strategy only if you want to permanently terminate the job.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        public Builder stopStrategy(String stopStrategy) {
            this.stopStrategy = stopStrategy;
            return this;
        }

        public StopJobRequestBody build() {
            return new StopJobRequestBody(this);
        } 

    } 

}
