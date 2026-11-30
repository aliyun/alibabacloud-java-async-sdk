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
 * {@link EngineVersionMetadataIndex} extends {@link TeaModel}
 *
 * <p>EngineVersionMetadataIndex</p>
 */
public class EngineVersionMetadataIndex extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("defaultEngineVersion")
    private String defaultEngineVersion;

    @com.aliyun.core.annotation.NameInMap("engineVersionMetadata")
    private java.util.List<EngineVersionMetadata> engineVersionMetadata;

    private EngineVersionMetadataIndex(Builder builder) {
        this.defaultEngineVersion = builder.defaultEngineVersion;
        this.engineVersionMetadata = builder.engineVersionMetadata;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EngineVersionMetadataIndex create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defaultEngineVersion
     */
    public String getDefaultEngineVersion() {
        return this.defaultEngineVersion;
    }

    /**
     * @return engineVersionMetadata
     */
    public java.util.List<EngineVersionMetadata> getEngineVersionMetadata() {
        return this.engineVersionMetadata;
    }

    public static final class Builder {
        private String defaultEngineVersion; 
        private java.util.List<EngineVersionMetadata> engineVersionMetadata; 

        private Builder() {
        } 

        private Builder(EngineVersionMetadataIndex model) {
            this.defaultEngineVersion = model.defaultEngineVersion;
            this.engineVersionMetadata = model.engineVersionMetadata;
        } 

        /**
         * <p>The default engine version that is used for a deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>vvr-6.0.1-flink-1.15</p>
         */
        public Builder defaultEngineVersion(String defaultEngineVersion) {
            this.defaultEngineVersion = defaultEngineVersion;
            return this;
        }

        /**
         * <p>The information about all supported engine versions.</p>
         */
        public Builder engineVersionMetadata(java.util.List<EngineVersionMetadata> engineVersionMetadata) {
            this.engineVersionMetadata = engineVersionMetadata;
            return this;
        }

        public EngineVersionMetadataIndex build() {
            return new EngineVersionMetadataIndex(this);
        } 

    } 

}
