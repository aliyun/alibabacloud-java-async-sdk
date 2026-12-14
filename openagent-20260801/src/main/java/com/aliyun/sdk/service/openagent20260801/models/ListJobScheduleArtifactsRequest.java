// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801.models;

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
 * {@link ListJobScheduleArtifactsRequest} extends {@link RequestModel}
 *
 * <p>ListJobScheduleArtifactsRequest</p>
 */
public class ListJobScheduleArtifactsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("jobScheduleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobScheduleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("fileTypes")
    private String fileTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    private ListJobScheduleArtifactsRequest(Builder builder) {
        super(builder);
        this.jobScheduleId = builder.jobScheduleId;
        this.fileTypes = builder.fileTypes;
        this.keyword = builder.keyword;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListJobScheduleArtifactsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobScheduleId
     */
    public String getJobScheduleId() {
        return this.jobScheduleId;
    }

    /**
     * @return fileTypes
     */
    public String getFileTypes() {
        return this.fileTypes;
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    public static final class Builder extends Request.Builder<ListJobScheduleArtifactsRequest, Builder> {
        private String jobScheduleId; 
        private String fileTypes; 
        private String keyword; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListJobScheduleArtifactsRequest request) {
            super(request);
            this.jobScheduleId = request.jobScheduleId;
            this.fileTypes = request.fileTypes;
            this.keyword = request.keyword;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>The ID of the scheduled task. The format is st_ followed by 32 hexadecimal characters. You can call ListAuthorizedJobSchedules to obtain the ID of a scheduled task for which you have artifact viewing permissions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>st_0123456789abcdef0123456789abcdef</p>
         */
        public Builder jobScheduleId(String jobScheduleId) {
            this.putPathParameter("jobScheduleId", jobScheduleId);
            this.jobScheduleId = jobScheduleId;
            return this;
        }

        /**
         * <p>Filters artifacts by file type. Separate multiple types with commas to form a union. Valid values: image (images), document (documents), spreadsheet (spreadsheets), ppt (presentations), html (web pages), code (code files), and other (others). If this parameter is not specified or is empty, no filtering by type is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>document,spreadsheet</p>
         */
        public Builder fileTypes(String fileTypes) {
            this.putQueryParameter("fileTypes", fileTypes);
            this.fileTypes = fileTypes;
            return this;
        }

        /**
         * <p>Filters artifacts by a literal substring of the actual file name. The path and source name are not matched. The maximum length is 1,024 characters. If this parameter is not specified or is an empty string, no filtering by file name is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>report</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The maximum number of records to return per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination cursor. The maximum length is 2,048 characters. Do not specify this parameter for the first query. For subsequent queries, keep the filter conditions unchanged and pass the non-empty nextToken returned in the previous response as is.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListJobScheduleArtifactsRequest build() {
            return new ListJobScheduleArtifactsRequest(this);
        } 

    } 

}
