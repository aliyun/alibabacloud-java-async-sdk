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
 * {@link ESIngestionConfiguration} extends {@link TeaModel}
 *
 * <p>ESIngestionConfiguration</p>
 */
public class ESIngestionConfiguration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("logstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstore;

    @com.aliyun.core.annotation.NameInMap("source")
    @com.aliyun.core.annotation.Validation(required = true)
    private ESIngestionConfigurationSource source;

    private ESIngestionConfiguration(Builder builder) {
        this.logstore = builder.logstore;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ESIngestionConfiguration create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return logstore
     */
    public String getLogstore() {
        return this.logstore;
    }

    /**
     * @return source
     */
    public ESIngestionConfigurationSource getSource() {
        return this.source;
    }

    public static final class Builder {
        private String logstore; 
        private ESIngestionConfigurationSource source; 

        private Builder() {
        } 

        private Builder(ESIngestionConfiguration model) {
            this.logstore = model.logstore;
            this.source = model.source;
        } 

        /**
         * <p>The Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The source.</p>
         * <p>This parameter is required.</p>
         */
        public Builder source(ESIngestionConfigurationSource source) {
            this.source = source;
            return this;
        }

        public ESIngestionConfiguration build() {
            return new ESIngestionConfiguration(this);
        } 

    } 

}
