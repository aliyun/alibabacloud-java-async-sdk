// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vod20170321.models;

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
 * {@link AddManifestEditTemplateRequest} extends {@link RequestModel}
 *
 * <p>AddManifestEditTemplateRequest</p>
 */
public class AddManifestEditTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Templates")
    private String templates;

    private AddManifestEditTemplateRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.templates = builder.templates;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddManifestEditTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return templates
     */
    public String getTemplates() {
        return this.templates;
    }

    public static final class Builder extends Request.Builder<AddManifestEditTemplateRequest, Builder> {
        private String name; 
        private String templates; 

        private Builder() {
            super();
        } 

        private Builder(AddManifestEditTemplateRequest request) {
            super(request);
            this.name = request.name;
            this.templates = request.templates;
        } 

        /**
         * <p>The name of the track template group.</p>
         * <ul>
         * <li>Required.</li>
         * <li>The name must be 1 to 128 characters in length and can contain Chinese characters, letters, digits, underscores (_), number signs (#), hyphens (-), and spaces.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>add-multilang-tracks</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * Templates.
         */
        public Builder templates(String templates) {
            this.putQueryParameter("Templates", templates);
            this.templates = templates;
            return this;
        }

        @Override
        public AddManifestEditTemplateRequest build() {
            return new AddManifestEditTemplateRequest(this);
        } 

    } 

}
