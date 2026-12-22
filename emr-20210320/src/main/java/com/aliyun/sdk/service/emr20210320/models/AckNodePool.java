// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link AckNodePool} extends {@link TeaModel}
 *
 * <p>AckNodePool</p>
 */
public class AckNodePool extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("NodePoolId")
    private String nodePoolId;

    @com.aliyun.core.annotation.NameInMap("NodeSelector")
    private AckNodeSelector nodeSelector;

    private AckNodePool(Builder builder) {
        this.nodePoolId = builder.nodePoolId;
        this.nodeSelector = builder.nodeSelector;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AckNodePool create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return nodePoolId
     */
    public String getNodePoolId() {
        return this.nodePoolId;
    }

    /**
     * @return nodeSelector
     */
    public AckNodeSelector getNodeSelector() {
        return this.nodeSelector;
    }

    public static final class Builder {
        private String nodePoolId; 
        private AckNodeSelector nodeSelector; 

        private Builder() {
        } 

        private Builder(AckNodePool model) {
            this.nodePoolId = model.nodePoolId;
            this.nodeSelector = model.nodeSelector;
        } 

        /**
         * <p>The node pool ID.</p>
         * 
         * <strong>example:</strong>
         * <p>npe76629caa1b14a73bf3e47c6d481****</p>
         */
        public Builder nodePoolId(String nodePoolId) {
            this.nodePoolId = nodePoolId;
            return this;
        }

        /**
         * <p>The ACK node selector.</p>
         */
        public Builder nodeSelector(AckNodeSelector nodeSelector) {
            this.nodeSelector = nodeSelector;
            return this;
        }

        public AckNodePool build() {
            return new AckNodePool(this);
        } 

    } 

}
