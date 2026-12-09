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
 * {@link HotReplaceSpec} extends {@link TeaModel}
 *
 * <p>HotReplaceSpec</p>
 */
public class HotReplaceSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PodNames")
    private java.util.List<String> podNames;

    @com.aliyun.core.annotation.NameInMap("PreparationTimeoutSeconds")
    private Integer preparationTimeoutSeconds;

    private HotReplaceSpec(Builder builder) {
        this.podNames = builder.podNames;
        this.preparationTimeoutSeconds = builder.preparationTimeoutSeconds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HotReplaceSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return podNames
     */
    public java.util.List<String> getPodNames() {
        return this.podNames;
    }

    /**
     * @return preparationTimeoutSeconds
     */
    public Integer getPreparationTimeoutSeconds() {
        return this.preparationTimeoutSeconds;
    }

    public static final class Builder {
        private java.util.List<String> podNames; 
        private Integer preparationTimeoutSeconds; 

        private Builder() {
        } 

        private Builder(HotReplaceSpec model) {
            this.podNames = model.podNames;
            this.preparationTimeoutSeconds = model.preparationTimeoutSeconds;
        } 

        /**
         * <p>The list of pods to be replaced, such as dlcxxx-master-0 and dlcxxx-worker-1.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *   &quot;dlcxxx-master-0&quot;,
         *   &quot;dlcxxx-worker-0&quot;
         * ]</p>
         */
        public Builder podNames(java.util.List<String> podNames) {
            this.podNames = podNames;
            return this;
        }

        /**
         * <p>The timeout period for preparing standby resources. Default value: 600 seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        public Builder preparationTimeoutSeconds(Integer preparationTimeoutSeconds) {
            this.preparationTimeoutSeconds = preparationTimeoutSeconds;
            return this;
        }

        public HotReplaceSpec build() {
            return new HotReplaceSpec(this);
        } 

    } 

}
