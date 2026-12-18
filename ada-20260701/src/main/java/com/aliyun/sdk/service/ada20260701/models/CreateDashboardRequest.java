// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link CreateDashboardRequest} extends {@link RequestModel}
 *
 * <p>CreateDashboardRequest</p>
 */
public class CreateDashboardRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CommitMessage")
    @com.aliyun.core.annotation.Validation(maxLength = 1024)
    private String commitMessage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(maxLength = 2000)
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FilterValues")
    private String filterValues;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(maxLength = 128, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SourceUploadId")
    private String sourceUploadId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Title")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String title;

    private CreateDashboardRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.commitMessage = builder.commitMessage;
        this.description = builder.description;
        this.filterValues = builder.filterValues;
        this.name = builder.name;
        this.source = builder.source;
        this.sourceUploadId = builder.sourceUploadId;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDashboardRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return commitMessage
     */
    public String getCommitMessage() {
        return this.commitMessage;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return filterValues
     */
    public String getFilterValues() {
        return this.filterValues;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return sourceUploadId
     */
    public String getSourceUploadId() {
        return this.sourceUploadId;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder extends Request.Builder<CreateDashboardRequest, Builder> {
        private String regionId; 
        private String commitMessage; 
        private String description; 
        private String filterValues; 
        private String name; 
        private String source; 
        private String sourceUploadId; 
        private String title; 

        private Builder() {
            super();
        } 

        private Builder(CreateDashboardRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.commitMessage = request.commitMessage;
            this.description = request.description;
            this.filterValues = request.filterValues;
            this.name = request.name;
            this.source = request.source;
            this.sourceUploadId = request.sourceUploadId;
            this.title = request.title;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The commit message for the initial version. It can be up to 1,024 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Initialize the revenue overview dashboard</p>
         */
        public Builder commitMessage(String commitMessage) {
            this.putBodyParameter("CommitMessage", commitMessage);
            this.commitMessage = commitMessage;
            return this;
        }

        /**
         * <p>The description of the dashboard. It can be up to 2,000 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Displays the daily revenue and order trends of core channels</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The initially confirmed filter value mapping as a JSON object string, where the key is <code>filterId</code>. The size cannot exceed 2 MiB. If not provided, the default filter values are used. Do not provide this parameter if it is already included in the uploaded envelope.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder filterValues(String filterValues) {
            this.putBodyParameter("FilterValues", filterValues);
            this.filterValues = filterValues;
            return this;
        }

        /**
         * <p>The URL name of the dashboard, which must be unique within the current tenant. It supports only lowercase letters, digits, underscores (<code>_</code>), and hyphens (<code>-</code>), and must be 1 to 128 characters in length. If not provided, the server-generated <code>DashboardId</code> is used by default.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue-dashboard</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The inline JSON string of the dashboard author source. The size cannot exceed 2 MiB. You must specify either this parameter or <code>SourceUploadId</code>, but not both. For specific fields, refer to the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;schemaVersion&quot;:2,&quot;changeOrigin&quot;:&quot;MANUAL&quot;,&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=\&quot;<a href="https://cdn.tailwindcss.com%5C%5C%22%3E">https://cdn.tailwindcss.com\\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=\&quot;root\&quot;&gt;<h1>Revenue overview dashboard</h1></main></body></html>&quot;,&quot;descriptor&quot;:{&quot;metadata&quot;:{&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;viewMode&quot;:&quot;snapshot&quot;},&quot;theme&quot;:{&quot;themeId&quot;:&quot;operating-ledger&quot;,&quot;themeVersion&quot;:1,&quot;colorMode&quot;:&quot;LIGHT&quot;},&quot;filters&quot;:[],&quot;queries&quot;:[],&quot;analysis&quot;:{&quot;modules&quot;:[]},&quot;insightSlots&quot;:[]}}</p>
         */
        public Builder source(String source) {
            this.putBodyParameter("Source", source);
            this.source = source;
            return this;
        }

        /**
         * <p>The ID of the ticket obtained through <code>CreateDashboardSourceUpload</code> after the upload is completed. You must specify either this parameter or <code>Source</code>, but not both. Repeated calls using the same ticket are idempotent and return the created dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>dsu_exampleUploadTicketPayload.0123456789abcdef0123456789abcdef0123456789a</p>
         */
        public Builder sourceUploadId(String sourceUploadId) {
            this.putBodyParameter("SourceUploadId", sourceUploadId);
            this.sourceUploadId = sourceUploadId;
            return this;
        }

        /**
         * <p>The display title of the dashboard. It must be 1 to 128 characters in length and cannot contain only whitespace characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Revenue overview dashboard</p>
         */
        public Builder title(String title) {
            this.putBodyParameter("Title", title);
            this.title = title;
            return this;
        }

        @Override
        public CreateDashboardRequest build() {
            return new CreateDashboardRequest(this);
        } 

    } 

}
