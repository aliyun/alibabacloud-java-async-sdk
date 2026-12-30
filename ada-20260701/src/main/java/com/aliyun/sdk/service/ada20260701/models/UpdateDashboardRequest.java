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
 * {@link UpdateDashboardRequest} extends {@link RequestModel}
 *
 * <p>UpdateDashboardRequest</p>
 */
public class UpdateDashboardRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CommitMessage")
    @com.aliyun.core.annotation.Validation(maxLength = 1024)
    private String commitMessage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dashboardId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(maxLength = 2000)
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpectedRevision")
    @com.aliyun.core.annotation.Validation(required = true)
    private String expectedRevision;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FilterValues")
    private String filterValues;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(maxLength = 128, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Patch")
    private String patch;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SourceUploadId")
    private String sourceUploadId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ThumbnailUploadId")
    private String thumbnailUploadId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ThumbnailVersion")
    private String thumbnailVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Title")
    @com.aliyun.core.annotation.Validation(maxLength = 128, minLength = 1)
    private String title;

    private UpdateDashboardRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.commitMessage = builder.commitMessage;
        this.dashboardId = builder.dashboardId;
        this.description = builder.description;
        this.expectedRevision = builder.expectedRevision;
        this.filterValues = builder.filterValues;
        this.name = builder.name;
        this.patch = builder.patch;
        this.source = builder.source;
        this.sourceUploadId = builder.sourceUploadId;
        this.thumbnailUploadId = builder.thumbnailUploadId;
        this.thumbnailVersion = builder.thumbnailVersion;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDashboardRequest create() {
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
     * @return dashboardId
     */
    public String getDashboardId() {
        return this.dashboardId;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return expectedRevision
     */
    public String getExpectedRevision() {
        return this.expectedRevision;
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
     * @return patch
     */
    public String getPatch() {
        return this.patch;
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
     * @return thumbnailUploadId
     */
    public String getThumbnailUploadId() {
        return this.thumbnailUploadId;
    }

    /**
     * @return thumbnailVersion
     */
    public String getThumbnailVersion() {
        return this.thumbnailVersion;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder extends Request.Builder<UpdateDashboardRequest, Builder> {
        private String regionId; 
        private String commitMessage; 
        private String dashboardId; 
        private String description; 
        private String expectedRevision; 
        private String filterValues; 
        private String name; 
        private String patch; 
        private String source; 
        private String sourceUploadId; 
        private String thumbnailUploadId; 
        private String thumbnailVersion; 
        private String title; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDashboardRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.commitMessage = request.commitMessage;
            this.dashboardId = request.dashboardId;
            this.description = request.description;
            this.expectedRevision = request.expectedRevision;
            this.filterValues = request.filterValues;
            this.name = request.name;
            this.patch = request.patch;
            this.source = request.source;
            this.sourceUploadId = request.sourceUploadId;
            this.thumbnailUploadId = request.thumbnailUploadId;
            this.thumbnailVersion = request.thumbnailVersion;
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
         * <p>The commit message for the version.</p>
         * 
         * <strong>example:</strong>
         * <p>Adjusted the auto-refresh interval to 30 seconds</p>
         */
        public Builder commitMessage(String commitMessage) {
            this.putBodyParameter("CommitMessage", commitMessage);
            this.commitMessage = commitMessage;
            return this;
        }

        /**
         * <p>The ID of the dashboard.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef</p>
         */
        public Builder dashboardId(String dashboardId) {
            this.putBodyParameter("DashboardId", dashboardId);
            this.dashboardId = dashboardId;
            return this;
        }

        /**
         * <p>The new description of the dashboard. The description can be up to 2,000 characters in length. Pass an empty string to clear the description.</p>
         * 
         * <strong>example:</strong>
         * <p>Displays quarterly revenue and year-over-year changes by region</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The current <code>Revision</code> of the dashboard, passed as-is for optimistic lock validation. Returns <code>409 Conflict.ResourceVersion</code> if the version does not match.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.2</p>
         */
        public Builder expectedRevision(String expectedRevision) {
            this.putBodyParameter("ExpectedRevision", expectedRevision);
            this.expectedRevision = expectedRevision;
            return this;
        }

        /**
         * <p>The confirmed filter values JSON string.</p>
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
         * <p>The URL name.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue-overview</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The partial change patch JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;meta&quot;:{&quot;refreshIntervalSeconds&quot;:30}}</p>
         */
        public Builder patch(String patch) {
            this.putBodyParameter("Patch", patch);
            this.patch = patch;
            return this;
        }

        /**
         * <p>The inline author source code JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;schemaVersion&quot;:2,&quot;changeOrigin&quot;:&quot;MANUAL&quot;,&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=&quot;<a href="https://cdn.tailwindcss.com%5C%22%3E">https://cdn.tailwindcss.com\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=&quot;root&quot;&gt;<h1>Revenue Overview Dashboard</h1></main></body></html>&quot;,&quot;descriptor&quot;:{&quot;metadata&quot;:{&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;viewMode&quot;:&quot;snapshot&quot;},&quot;theme&quot;:{&quot;themeId&quot;:&quot;operating-ledger&quot;,&quot;themeVersion&quot;:1,&quot;colorMode&quot;:&quot;LIGHT&quot;},&quot;filters&quot;:[],&quot;queries&quot;:[],&quot;analysis&quot;:{&quot;modules&quot;:[]},&quot;insightSlots&quot;:[]}}</p>
         */
        public Builder source(String source) {
            this.putBodyParameter("Source", source);
            this.source = source;
            return this;
        }

        /**
         * <p>The <code>dsu_</code>-prefixed upload ticket ID returned by <code>CreateDashboardSourceUpload</code>. Used to create a new version for large source code. Mutually exclusive with <code>Source</code> and <code>Patch</code> (choose one of the three).</p>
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
         * <p>The <code>dsu_</code>-prefixed upload ticket ID returned by <code>CreateDashboardSourceUpload</code> (with <code>Purpose=THUMBNAIL</code>). Used to persistently bind a WebP thumbnail to the dashboard. Mutually exclusive with <code>Source</code>, <code>SourceUploadId</code>, and <code>Patch</code>. When passed alone, it requires <code>EDIT</code> or <code>OWNER</code> permissions and a matching <code>ExpectedRevision</code>. It does not increment the <code>Revision</code> or create a new version (<code>ExpectedRevision</code> only prevents changes to the dashboard body; concurrent double-writes within the same version follow a last-write-wins rule, and cross-version writes do not overwrite each other. If the result is unknown, read back the target version first by calling <code>GetDashboard(IncludeContent=true, DashboardVersion=...)</code>). It can be combined with <code>Name</code>, <code>Title</code>, or <code>Description</code> (passing <code>Name</code> only increments the <code>Revision</code>, while passing <code>Title</code> or <code>Description</code> creates a new version and increments the <code>Revision</code>. If <code>ThumbnailVersion</code> is omitted, the former binds to the current latest version, and the latter binds to the newly created version). During the binding phase, the actual object size (≤ 512 KiB) and RIFF/WEBP file header are validated, and the response directly signs the thumbnail bound in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>dsu_exampleThumbnailUploadTicket.0123456789abcdef0123456789abcdef0123456789a</p>
         */
        public Builder thumbnailUploadId(String thumbnailUploadId) {
            this.putBodyParameter("ThumbnailUploadId", thumbnailUploadId);
            this.thumbnailUploadId = thumbnailUploadId;
            return this;
        }

        /**
         * <p>The dashboard version number to which the thumbnail is bound. Valid only when <code>ThumbnailUploadId</code> is also passed. If omitted: binding alone or combined with <code>Name</code> binds to the current latest version, while combined with <code>Title</code> or <code>Description</code> binds to the newly created version. If explicitly specified, it must be an existing version of the same tenant and dashboard prior to this update.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder thumbnailVersion(String thumbnailVersion) {
            this.putBodyParameter("ThumbnailVersion", thumbnailVersion);
            this.thumbnailVersion = thumbnailVersion;
            return this;
        }

        /**
         * <p>The new display title of the dashboard. The title must be 1 to 128 characters in length and cannot contain only whitespace characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Revenue Overview Dashboard (Quarterly)</p>
         */
        public Builder title(String title) {
            this.putBodyParameter("Title", title);
            this.title = title;
            return this;
        }

        @Override
        public UpdateDashboardRequest build() {
            return new UpdateDashboardRequest(this);
        } 

    } 

}
