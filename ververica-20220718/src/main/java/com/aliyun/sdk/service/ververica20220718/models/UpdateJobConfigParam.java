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
 * {@link UpdateJobConfigParam} extends {@link TeaModel}
 *
 * <p>UpdateJobConfigParam</p>
 */
public class UpdateJobConfigParam extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("newFlinkConf")
    private java.util.Map<String, ?> newFlinkConf;

    private UpdateJobConfigParam(Builder builder) {
        this.newFlinkConf = builder.newFlinkConf;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateJobConfigParam create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return newFlinkConf
     */
    public java.util.Map<String, ?> getNewFlinkConf() {
        return this.newFlinkConf;
    }

    public static final class Builder {
        private java.util.Map<String, ?> newFlinkConf; 

        private Builder() {
        } 

        private Builder(UpdateJobConfigParam model) {
            this.newFlinkConf = model.newFlinkConf;
        } 

        /**
         * <p>The job parameter settings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;table.exec.parallelism：4&quot;}</p>
         */
        public Builder newFlinkConf(java.util.Map<String, ?> newFlinkConf) {
            this.newFlinkConf = newFlinkConf;
            return this;
        }

        public UpdateJobConfigParam build() {
            return new UpdateJobConfigParam(this);
        } 

    } 

}
