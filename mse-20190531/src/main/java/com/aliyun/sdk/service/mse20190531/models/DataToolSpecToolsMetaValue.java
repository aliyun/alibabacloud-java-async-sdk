// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mse20190531.models;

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
 * {@link DataToolSpecToolsMetaValue} extends {@link TeaModel}
 *
 * <p>DataToolSpecToolsMetaValue</p>
 */
public class DataToolSpecToolsMetaValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.NameInMap("Templates")
    private java.util.Map<String, ?> templates;

    private DataToolSpecToolsMetaValue(Builder builder) {
        this.enabled = builder.enabled;
        this.templates = builder.templates;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataToolSpecToolsMetaValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return templates
     */
    public java.util.Map<String, ?> getTemplates() {
        return this.templates;
    }

    public static final class Builder {
        private Boolean enabled; 
        private java.util.Map<String, ?> templates; 

        private Builder() {
        } 

        private Builder(DataToolSpecToolsMetaValue model) {
            this.enabled = model.enabled;
            this.templates = model.templates;
        } 

        /**
         * <p>Specifies whether the tool is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The protocol conversion template configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;http&quot;: {&quot;requestTemplate&quot;: {&quot;url&quot;: &quot;<a href="https://api.example.com/endpoint/%7B%7B.args.NewArg1%7D%7D">https://api.example.com/endpoint/{{.args.NewArg1}}</a>&quot;, &quot;method&quot;: &quot;GET&quot;, &quot;headers&quot;: [{&quot;key&quot;: &quot;Authorization&quot;, &quot;value&quot;: &quot;Bearer {{.security.token}}&quot;}]}, &quot;responseTemplate&quot;: {&quot;body&quot;: &quot;{{.}}&quot;}, &quot;argsPosition&quot;: {&quot;NewArg1&quot;: &quot;path&quot;}}}</p>
         */
        public Builder templates(java.util.Map<String, ?> templates) {
            this.templates = templates;
            return this;
        }

        public DataToolSpecToolsMetaValue build() {
            return new DataToolSpecToolsMetaValue(this);
        } 

    } 

}
