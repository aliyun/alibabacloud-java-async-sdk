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
 * {@link SavepointStatus} extends {@link TeaModel}
 *
 * <p>SavepointStatus</p>
 */
public class SavepointStatus extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("failure")
    private SavepointFailure failure;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    private SavepointStatus(Builder builder) {
        this.failure = builder.failure;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SavepointStatus create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return failure
     */
    public SavepointFailure getFailure() {
        return this.failure;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder {
        private SavepointFailure failure; 
        private String state; 

        private Builder() {
        } 

        private Builder(SavepointStatus model) {
            this.failure = model.failure;
            this.state = model.state;
        } 

        /**
         * <p>The details of the failure to create a savepoint for the deployment.</p>
         */
        public Builder failure(SavepointFailure failure) {
            this.failure = failure;
            return this;
        }

        /**
         * <p>The status of the savepoint that is created for the deployment. Valid values:</p>
         * <ul>
         * <li>STARTED</li>
         * <li>COMPLETED</li>
         * <li>FAILED</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public SavepointStatus build() {
            return new SavepointStatus(this);
        } 

    } 

}
