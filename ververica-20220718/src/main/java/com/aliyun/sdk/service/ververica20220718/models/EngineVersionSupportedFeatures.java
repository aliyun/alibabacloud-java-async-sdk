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
 * {@link EngineVersionSupportedFeatures} extends {@link TeaModel}
 *
 * <p>EngineVersionSupportedFeatures</p>
 */
public class EngineVersionSupportedFeatures extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("supportNativeSavepoint")
    private Boolean supportNativeSavepoint;

    @com.aliyun.core.annotation.NameInMap("useForSqlDeployments")
    private Boolean useForSqlDeployments;

    private EngineVersionSupportedFeatures(Builder builder) {
        this.supportNativeSavepoint = builder.supportNativeSavepoint;
        this.useForSqlDeployments = builder.useForSqlDeployments;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EngineVersionSupportedFeatures create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return supportNativeSavepoint
     */
    public Boolean getSupportNativeSavepoint() {
        return this.supportNativeSavepoint;
    }

    /**
     * @return useForSqlDeployments
     */
    public Boolean getUseForSqlDeployments() {
        return this.useForSqlDeployments;
    }

    public static final class Builder {
        private Boolean supportNativeSavepoint; 
        private Boolean useForSqlDeployments; 

        private Builder() {
        } 

        private Builder(EngineVersionSupportedFeatures model) {
            this.supportNativeSavepoint = model.supportNativeSavepoint;
            this.useForSqlDeployments = model.useForSqlDeployments;
        } 

        /**
         * <p>Specifies whether the engine version can be used to create a native savepoint.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder supportNativeSavepoint(Boolean supportNativeSavepoint) {
            this.supportNativeSavepoint = supportNativeSavepoint;
            return this;
        }

        /**
         * <p>Specifies whether the engine version can be used to submit an SQL deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder useForSqlDeployments(Boolean useForSqlDeployments) {
            this.useForSqlDeployments = useForSqlDeployments;
            return this;
        }

        public EngineVersionSupportedFeatures build() {
            return new EngineVersionSupportedFeatures(this);
        } 

    } 

}
