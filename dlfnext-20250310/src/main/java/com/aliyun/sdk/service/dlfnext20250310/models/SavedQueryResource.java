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
         * <p>资源提供方，固定为 DLF。</p>
         * <p>This parameter is required.</p>
         */
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        /**
         * <p>可扩展的 Fusion tier 标识，例如 standard、preview。非空且不能全为空白，最多 32 个 Unicode 字符；保存时不校验规格是否已启用。</p>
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
