package io.algorithm.codes.models.dto;

import java.util.List;

/*
============================================================
MSTResponse (Main API Response)
============================================================

Purpose:
Complete response object for the /route/optimize endpoint.

Contains everything the frontend needs to render
the disaster relief route visualization:

1. source  - Relief center location (highlighted differently)
2. nodes   - All locations in the route
3. edges   - Connections with embedded coordinates
4. summary - Route statistics

Example JSON output:
{
    "source": { "id": 0, "x": 10.0, "y": 10.0 },
    "nodes": [...],
    "edges": [...],
    "summary": {
        "totalWeight": 14.60,
        "nodeCount": 5,
        "edgeCount": 4,
        "priority": "HIGH"
    }
}

Frontend Benefits:
- Self-contained: No additional API calls needed
- Direct rendering: Coordinates embedded in edges
- Stats ready: Summary data for UI display
*/
public class MSTResponse {

    private NodeDTO source;
    private List<NodeDTO> nodes;
    private List<EdgeDTO> edges;
    private RouteSummaryDTO summary;

    public MSTResponse() {}

    public MSTResponse(NodeDTO source, List<NodeDTO> nodes,
                       List<EdgeDTO> edges, RouteSummaryDTO summary) {
        this.source = source;
        this.nodes = nodes;
        this.edges = edges;
        this.summary = summary;
    }

    // Getters and Setters
    public NodeDTO getSource() { return source; }
    public void setSource(NodeDTO source) {
        this.source = source;
    }

    public List<NodeDTO> getNodes() { return nodes; }
    public void setNodes(List<NodeDTO> nodes) {
        this.nodes = nodes;
    }

    public List<EdgeDTO> getEdges() { return edges; }
    public void setEdges(List<EdgeDTO> edges) {
        this.edges = edges;
    }

    public RouteSummaryDTO getSummary() { return summary; }
    public void setSummary(RouteSummaryDTO summary) {
        this.summary = summary;
    }
}