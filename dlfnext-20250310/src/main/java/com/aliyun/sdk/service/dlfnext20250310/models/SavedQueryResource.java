// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link SavedQueryResource} extends {@link TeaModel}
 *
 * <p>SavedQueryResource</p>
 */
public class SavedQueryResource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("provider")
    @com.aliyun.core.annotation.Validation(required = true)
    private String provider;

    @com.aliyun.core.annotation.NameInMap("spec")
    @com.aliyun.core.annotation.Validation(required = true)
    private String spec;

    private SavedQueryResource(Builder builder) {
        this.provider = builder.provider;
        this.spec = builder.spec;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SavedQueryResource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return provider
     */
    public String getProvider() {
        return this.provider;
    }

    /**
     * @return spec
     */
    public String getSpec() {
        return this.spec;
    }

    public static final class Builder {
        private String provider; 
        private String spec; 

        private Builder() {
        } 

        private Builder(SavedQueryResource model) {
            this.provider = model.provider;
            this.spec = model.spec;
        } 

        /**
         * <p>The resource provider. The value is fixed to DLF.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DLF</p>
         */
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        /**
         * <p>The extensible Fusion tier identifier, such as standard or preview. The value cannot be empty or consist only of whitespace, and can contain up to 32 Unicode characters. The system does not verify whether the specification is enabled when saving the value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder spec(String spec) {
            this.spec = spec;
            return this;
        }

        public SavedQueryResource build() {
            return new SavedQueryResource(this);
        } 

    } 

}
