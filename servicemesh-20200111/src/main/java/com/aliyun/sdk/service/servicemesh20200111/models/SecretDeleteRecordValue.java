// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.servicemesh20200111.models;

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
 * {@link SecretDeleteRecordValue} extends {@link TeaModel}
 *
 * <p>SecretDeleteRecordValue</p>
 */
public class SecretDeleteRecordValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("State")
    private String state;

    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    private SecretDeleteRecordValue(Builder builder) {
        this.state = builder.state;
        this.clusterId = builder.clusterId;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SecretDeleteRecordValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    public static final class Builder {
        private String state; 
        private String clusterId; 
        private String message; 

        private Builder() {
        } 

        private Builder(SecretDeleteRecordValue model) {
            this.state = model.state;
            this.clusterId = model.clusterId;
            this.message = model.message;
        } 

        /**
         * <p>The status of the key deletion. Valid values:</p>
         * <ul>
         * <li><p><code>success</code>: The key was deleted.</p>
         * </li>
         * <li><p><code>fail</code>: The deletion failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>BD65C0AD-D3C6-48D3-8D93-38D2015C****</p>
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The error message that is returned if an error occurs. This parameter is empty if the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>timeout</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public SecretDeleteRecordValue build() {
            return new SecretDeleteRecordValue(this);
        } 

    } 

}
