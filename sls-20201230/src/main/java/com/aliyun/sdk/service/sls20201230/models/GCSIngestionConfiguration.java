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
 * {@link GCSIngestionConfiguration} extends {@link TeaModel}
 *
 * <p>GCSIngestionConfiguration</p>
 */
public class GCSIngestionConfiguration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("logstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstore;

    @com.aliyun.core.annotation.NameInMap("source")
    @com.aliyun.core.annotation.Validation(required = true)
    private GCSIngestionConfigurationSource source;

    private GCSIngestionConfiguration(Builder builder) {
        this.logstore = builder.logstore;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GCSIngestionConfiguration create() {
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
    public GCSIngestionConfigurationSource getSource() {
        return this.source;
    }

    public static final class Builder {
        private String logstore; 
        private GCSIngestionConfigurationSource source; 

        private Builder() {
        } 

        private Builder(GCSIngestionConfiguration model) {
            this.logstore = model.logstore;
            this.source = model.source;
        } 

        /**
         * <p>The name of the destination logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>myLogstore</p>
         */
        public Builder logstore(String logstore) {
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The data source configuration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder source(GCSIngestionConfigurationSource source) {
            this.source = source;
            return this;
        }

        public GCSIngestionConfiguration build() {
            return new GCSIngestionConfiguration(this);
        } 

    } 

}
