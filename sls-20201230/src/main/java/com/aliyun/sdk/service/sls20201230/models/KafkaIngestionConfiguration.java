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
 * {@link KafkaIngestionConfiguration} extends {@link TeaModel}
 *
 * <p>KafkaIngestionConfiguration</p>
 */
public class KafkaIngestionConfiguration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("logstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstore;

    @com.aliyun.core.annotation.NameInMap("source")
    @com.aliyun.core.annotation.Validation(required = true)
    private KafkaIngestionConfigurationSource source;

    private KafkaIngestionConfiguration(Builder builder) {
        this.logstore = builder.logstore;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static KafkaIngestionConfiguration create() {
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
    public KafkaIngestionConfigurationSource getSource() {
        return this.source;
    }

    public static final class Builder {
        private String logstore; 
        private KafkaIngestionConfigurationSource source; 

        private Builder() {
        } 

        private Builder(KafkaIngestionConfiguration model) {
            this.logstore = model.logstore;
            this.source = model.source;
        } 

        /**
         * <p>logstore</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>logstore</p>
         */
        public Builder logstore(String logstore) {
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The datasource config for the Kafka import task.</p>
         * <p>This parameter is required.</p>
         */
        public Builder source(KafkaIngestionConfigurationSource source) {
            this.source = source;
            return this;
        }

        public KafkaIngestionConfiguration build() {
            return new KafkaIngestionConfiguration(this);
        } 

    } 

}
